package backend.service;

import backend.dto.ForgotPasswordRequest;
import backend.dto.VerifyOtpRequest;
import backend.entity.PasswordResetOtp;
import backend.entity.User;
import backend.repository.PasswordResetOtpRepository;
import backend.repository.UserRepository;
import backend.dto.ResetPasswordRequest;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;


@Service
public class PasswordResetService {

    private final UserRepository userRepository;
    private final PasswordResetOtpRepository otpRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

   public PasswordResetService(
        UserRepository userRepository,
        PasswordResetOtpRepository otpRepository,
        PasswordEncoder passwordEncoder,
        EmailService emailService) {

    this.userRepository = userRepository;
    this.otpRepository = otpRepository;
    this.passwordEncoder = passwordEncoder;
    this.emailService = emailService;
}

    public String generateOtp() {

        int otp =
                100000 + new Random().nextInt(900000);

        return String.valueOf(otp);
    }

    public String forgotPassword(
            ForgotPasswordRequest request) {

        User user = userRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new RuntimeException("Email not found"));

        String otp = generateOtp();

        PasswordResetOtp passwordResetOtp =
                otpRepository
                        .findByEmail(user.getEmail())
                        .orElse(new PasswordResetOtp());

        passwordResetOtp.setEmail(user.getEmail());
        passwordResetOtp.setOtp(otp);
        passwordResetOtp.setExpiryTime(
                LocalDateTime.now().plusMinutes(10)
        );
        otpRepository.save(passwordResetOtp);

emailService.sendOtp(
        user.getEmail(),
        otp
);

return "OTP sent successfully";

}

    public String verifyOtp(
        VerifyOtpRequest request) {

    PasswordResetOtp otpRecord =
            otpRepository
                    .findByEmailAndOtp(
                            request.getEmail(),
                            request.getOtp()
                    )
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "Invalid OTP"));

    if (otpRecord.getExpiryTime().isBefore(
            LocalDateTime.now())) {

        throw new RuntimeException(
                "OTP Expired");
    }

    return "OTP Verified";
}

public String resetPassword(
        ResetPasswordRequest request) {

    User user = userRepository
            .findByEmail(request.getEmail())
            .orElseThrow(() ->
                    new RuntimeException("User not found"));

    user.setPassword(
            passwordEncoder.encode(
                    request.getNewPassword()
            )
    );

    userRepository.save(user);

    return "Password Reset Successful";
}
}