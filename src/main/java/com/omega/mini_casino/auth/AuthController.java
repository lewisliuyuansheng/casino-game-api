package com.omega.mini_casino.auth;

import com.omega.mini_casino.base.ApiResponse;
import com.omega.mini_casino.security.jwt.JwtUtils;
import com.omega.mini_casino.user.User;
import com.omega.mini_casino.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final UserService userService;
    private final JwtUtils jwtUtil;

    // ---------------- Login ----------------
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@RequestBody LoginRequest loginReq) {

        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(loginReq.getUsername(), loginReq.getPassword())
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String username = authentication.getName();
        String token = jwtUtil.generateJwtToken(authentication);

        LoginResponse loginRes = new LoginResponse(username, token);

        return ResponseEntity.status(HttpStatus.OK).body(
            ApiResponse.<LoginResponse>builder()
                .success(true)
                .message("Login successful")
                .data(loginRes)
                .httpStatus(HttpStatus.OK.value())
                .build()
        );
    }

    // ---------------- Register ----------------
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<User>> register(@RequestBody RegisterRequest registrationReq) {

        User user = new User();
        user.setUsername(registrationReq.getUsername());
        user.setFirstName(registrationReq.getFirstName());
        user.setLastName(registrationReq.getLastName());
        user.setEmail(registrationReq.getEmail());
        user.setDateOfBirth(registrationReq.getDateOfBirth());
        user.setRole("USER");

        // Encode password
        String encodedPassword = bCryptPasswordEncoder.encode(registrationReq.getPassword());
        user.setPassword(encodedPassword);

        // Save user
        User newUser = userService.createUser(user);

        return ResponseEntity.status(HttpStatus.CREATED).body(
            ApiResponse.<User>builder()
                .success(true)
                .message("User registered successfully")
                .data(newUser)
                .httpStatus(HttpStatus.CREATED.value())
                .build()
        );
    }
}
