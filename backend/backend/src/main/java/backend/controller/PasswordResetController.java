package backend.controller;

import backend.dto.ForgotPasswordRequest;
import backend.dto.ResetPasswordRequest;
import backend.dto.VerifyOtpRequest;
import backend.service.PasswordResetService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/password")
public class PasswordResetController {

    private final PasswordResetService passwordResetService;
    

    public PasswordResetController(
            PasswordResetService passwordResetService) {

        this.passwordResetService =
                passwordResetService;
    }

    @PostMapping("/forgot")
    public String forgotPassword(
            @RequestBody ForgotPasswordRequest request) {
                System.out.println("Forgot password called: "
                        + request.getEmail());

        return passwordResetService
                .forgotPassword(request);
    }

    @PostMapping("/verify-otp")
public String verifyOtp(
        @RequestBody VerifyOtpRequest request) {

    return passwordResetService
            .verifyOtp(request);
}

@PostMapping("/reset")
public String resetPassword(
        @RequestBody ResetPasswordRequest request) {

    return passwordResetService
            .resetPassword(request);
}

}