package com.personal.project_auth.controller;

import com.personal.project_auth.dto.AuthResponse;
import com.personal.project_auth.dto.LoginRequest;
import com.personal.project_auth.dto.SignupRequest;
import com.personal.project_auth.dto.VerifyOtpRequest;
import com.personal.project_auth.exception.InvalidOtpException;
import com.personal.project_auth.exception.UserAlreadyExistsException;
import com.personal.project_auth.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signup(@Valid @RequestBody SignupRequest request) {
        try {
            String message = authService.signup(request.getUsername(), request.getEmail(), request.getPassword());
            return ResponseEntity.ok(new AuthResponse(message, true));
        } catch (UserAlreadyExistsException e) {
            return ResponseEntity.badRequest().body(new AuthResponse(e.getMessage(), false));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(new AuthResponse("Signup failed: " + e.getMessage(), false));
        }
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<AuthResponse> verifyOtp(@Valid @RequestBody VerifyOtpRequest request) {
        try {
            authService.verifyOtp(request.getEmail(), request.getOtp());
            return ResponseEntity.ok(new AuthResponse("OTP verified successfully! Account is now active.", true));
        } catch (InvalidOtpException e) {
            return ResponseEntity.badRequest().body(new AuthResponse(e.getMessage(), false));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(new AuthResponse("Verification failed: " + e.getMessage(), false));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        try {
            String token = authService.login(request.getEmail(), request.getPassword());
            // Get user details
            var user = authService.getUserByEmail(request.getEmail());
            return ResponseEntity.ok(new AuthResponse("Login successful!", true, token, user.getUsername(), user.getEmail()));
        } catch (InvalidOtpException e) {
            return ResponseEntity.badRequest().body(new AuthResponse(e.getMessage(), false));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(new AuthResponse("Login failed: " + e.getMessage(), false));
        }
    }

    @PostMapping("/resend-otp")
    public ResponseEntity<AuthResponse> resendOtp(@RequestParam String email) {
        try {
            authService.resendOtp(email);
            return ResponseEntity.ok(new AuthResponse("OTP resent successfully! Check your email.", true));
        } catch (InvalidOtpException e) {
            return ResponseEntity.badRequest().body(new AuthResponse(e.getMessage(), false));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(new AuthResponse("Failed to resend OTP: " + e.getMessage(), false));
        }
    }
}
