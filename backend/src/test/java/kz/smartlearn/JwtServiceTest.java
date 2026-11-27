package kz.smartlearn;

import static org.junit.jupiter.api.Assertions.*;

import io.jsonwebtoken.JwtException;
import kz.smartlearn.security.JwtService;
import org.junit.jupiter.api.Test;

class JwtServiceTest {
    private final JwtService jwt = new JwtService("test-secret-key-that-is-at-least-32-bytes");

    @Test
    void tokenContainsEmail() {
        assertEquals("a@b.kz", jwt.email(jwt.create("a@b.kz")));
    }

    @Test
    void brokenTokenIsRejected() {
        assertThrows(JwtException.class, () -> jwt.email(jwt.create("a@b.kz") + "x"));
    }
}
