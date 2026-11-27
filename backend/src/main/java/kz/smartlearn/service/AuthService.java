package kz.smartlearn.service;

import kz.smartlearn.dto.*;
import kz.smartlearn.exception.*;
import kz.smartlearn.mapper.Mapper;
import kz.smartlearn.model.*;
import kz.smartlearn.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import kz.smartlearn.security.JwtService;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final AuthenticationManager authManager;
    private final JwtService jwt;

    @Transactional
    public AuthResponse register(RegisterRequest r) {
        String email = r.email().toLowerCase();
        if (users.existsByEmail(email)) {
            throw new ConflictException("Бұл email тіркелген");
        }
        User user = users.save(User.builder()
                .name(r.name()).email(email)
                .password(encoder.encode(r.password()))
                .role(Role.USER)
                .build());
        return response(user);
    }

    public AuthResponse login(LoginRequest r) {
        String email = r.email().toLowerCase();
        authManager.authenticate(new UsernamePasswordAuthenticationToken(email, r.password()));
        return response(users.findByEmail(email).orElseThrow());
    }

    private AuthResponse response(User user) {
        return new AuthResponse(jwt.create(user.getEmail()), user.getName(), user.getRole().name());
    }
}
