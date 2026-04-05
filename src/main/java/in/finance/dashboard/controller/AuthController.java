package in.finance.dashboard.controller;

import in.finance.dashboard.dto.LoginRequestDto;
import in.finance.dashboard.entity.User;
import in.finance.dashboard.exception.InvalidCredentialsException;
import in.finance.dashboard.exception.ResourceNotFoundException;
import in.finance.dashboard.security.JwtUtil;
import in.finance.dashboard.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

import static in.finance.dashboard.constants.SecurityConstants.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    AuthController(UserService userService, JwtUtil jwtUtil, PasswordEncoder passwordEncoder) {

        this.userService = userService;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;

    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequestDto request) {

        User user;

        try {
            user = userService.getUserByEmail(request.getEmail());
        } catch (ResourceNotFoundException e) {

            throw new InvalidCredentialsException(INVALID_CREDENTIALS);
        }

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new InvalidCredentialsException(INVALID_CREDENTIALS);
        }

        String token = jwtUtil.generateToken(
                user.getEmail(),
                user.getRole().name()
        );

        return ResponseEntity.ok(Map.of(
                TOKEN, token,
                TYPE, TOKEN_PREFIX
        ));
    }


}
