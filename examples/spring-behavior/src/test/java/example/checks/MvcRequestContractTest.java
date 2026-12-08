package example.checks;

import java.io.IOException;
import java.util.UUID;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.filter.OncePerRequestFilter;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class MvcRequestContractTest {
    private final MockMvc mvc = MockMvcBuilders.standaloneSetup(new QuoteController())
            .setControllerAdvice(new QuoteErrors())
            .addFilters(new RequestIdFilter())
            .build();

    @Test
    void calculatesQuoteFromJson() throws Exception {
        mvc.perform(post("/quotes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"quantity": 3}
                                """))
                .andExpect(status().isOk())
                .andExpect(header().exists("X-Request-Id"))
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.totalCents").value(375));
    }

    @Test
    void rejectsQuantityOutsideRange() throws Exception {
        mvc.perform(post("/quotes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"quantity": 0}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(header().exists("X-Request-Id"))
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.type").value("about:blank"))
                .andExpect(jsonPath("$.title").value("Bad Request"))
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.instance").value("/quotes"))
                .andExpect(jsonPath("$.detail").value("Проверьте значения полей запроса."))
                .andExpect(jsonPath("$.code").value("invalid_quote"))
                .andExpect(jsonPath("$.fields[0]").value("quantity"));
    }

    record QuoteRequest(@Min(1) @Max(100) int quantity) {}
    record Quote(int totalCents) {}

    @RestController
    static class QuoteController {
        @PostMapping(path = "/quotes", consumes = MediaType.APPLICATION_JSON_VALUE)
        Quote calculate(@Valid @RequestBody QuoteRequest request) {
            return new Quote(125 * request.quantity());
        }
    }

    @RestControllerAdvice
    static class QuoteErrors {
        @ExceptionHandler(MethodArgumentNotValidException.class)
        ProblemDetail invalidQuote(MethodArgumentNotValidException error) {
            var problem = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,
                    "Проверьте значения полей запроса.");
            problem.setProperty("code", "invalid_quote");
            problem.setProperty("fields", error.getBindingResult().getFieldErrors().stream()
                    .map(field -> field.getField()).distinct().sorted().toList());
            return problem;
        }
    }

    static class RequestIdFilter extends OncePerRequestFilter {
        @Override
        protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                FilterChain chain) throws ServletException, IOException {
            response.setHeader("X-Request-Id", UUID.randomUUID().toString());
            chain.doFilter(request, response);
        }
    }
}
