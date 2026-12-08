package learning.testing;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(classes = RedisIT.Application.class, webEnvironment = SpringBootTest.WebEnvironment.NONE)
@Testcontainers
class RedisIT {
    @SpringBootConfiguration
    @EnableAutoConfiguration
    static class Application {}

    @Container
    static final GenericContainer<?> redis =
            new GenericContainer<>("redis:7.2.8-alpine").withExposedPorts(6379);

    @DynamicPropertySource
    static void configureRedis(DynamicPropertyRegistry registry) {
        registry.add("spring.data.redis.host", redis::getHost);
        registry.add("spring.data.redis.port", redis::getFirstMappedPort);
    }

    @Test
    @DirtiesContext
    void conditionalWriteRejectsDuplicate(@Autowired StringRedisTemplate template) {
        var orders = template.opsForValue();
        assertEquals(Boolean.TRUE, orders.setIfAbsent("order:42", "created"));
        assertEquals(Boolean.FALSE, orders.setIfAbsent("order:42", "changed"));
        assertEquals("created", orders.get("order:42"));
    }
}
