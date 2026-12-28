package com.techcycle.service;

import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.techcycle.dtos.AuthReq;
import com.techcycle.dtos.AuthResp;
import com.techcycle.dtos.RegisterReq;
import com.techcycle.dtos.UserResp;
import com.techcycle.entities.Role;
import com.techcycle.entities.User;
import com.techcycle.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository repo;
    private final PasswordEncoder encoder;
    // Spring Security supplied AuthenticationManager
    private final AuthenticationManager authManager;

    @Override
    public UserResp register(RegisterReq req) {
        // Admin and tester accounts are NOT created through public registration
        if (req.role() == Role.ROLE_ADMIN || req.role() == Role.ROLE_TESTER) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Only BUYER or SELLER can register");
        }
        if (repo.existsByEmail(req.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already registered");
        }

        User user = new User();
        user.setFirstName(req.firstName());
        user.setLastName(req.lastName());
        user.setEmail(req.email());
        user.setPassword(encoder.encode(req.password())); // BCrypt hash
        user.setPhone(req.phone());
        user.setRole(req.role());
        user.setBusinessName(req.businessName());
        user.setCity(req.city());
        user.setArea(req.area());

        User saved = repo.save(user);
        return new UserResp(saved.getId(), saved.getFirstName(), saved.getLastName(),
                saved.getEmail(), saved.getRole());
    }

    @Override
    public AuthResp signIn(AuthReq request) {
        UsernamePasswordAuthenticationToken authToken =
                new UsernamePasswordAuthenticationToken(request.email(), request.password());
        log.info("Before calling authenticate {}", authToken.isAuthenticated());
        // throws an exception (HTTP 401) if email or password is wrong
        Authentication authenticationResp = authManager.authenticate(authToken);
        log.info("After calling authenticate {}", authenticationResp.isAuthenticated());
        // TODO (Day 4): generate and return a real JWT here
        return new AuthResp("JWT will be added here", "Successful authentication!");
    }
}
