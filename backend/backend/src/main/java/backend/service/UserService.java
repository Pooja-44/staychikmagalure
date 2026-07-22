package backend.service;

import backend.dto.RegisterRequest;
import backend.entity.User;
import backend.entity.UserRole;
import backend.repository.UserRepository;
import org.springframework.stereotype.Service;
import backend.exception.EmailAlreadyExistsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import backend.dto.LoginRequest;
import backend.exception.InvalidCredentialsException;
import backend.dto.LoginResponse;
import backend.jwt.JwtService;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;


    
public UserService(UserRepository userRepository,
                   PasswordEncoder passwordEncoder,
                   JwtService jwtService) {

    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
    this.jwtService = jwtService;
}


    public User register(RegisterRequest request)
     {
        if(userRepository.findByEmail(request.getEmail()).isPresent()) 
        {
       throw new EmailAlreadyExistsException("Email already exists");
      }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setMobile(request.getMobile());
        user.setPassword(
        passwordEncoder.encode(
                request.getPassword()));
        user.setRole(UserRole.TOURIST);

        return userRepository.save(user);
    }
    public LoginResponse login(LoginRequest request) {

    User user = userRepository
            .findByEmail(request.getEmail())
            .orElseThrow(() ->
                    new InvalidCredentialsException("Invalid email"));

    boolean passwordMatches =
            passwordEncoder.matches(
                    request.getPassword(),
                    user.getPassword());

    if (!passwordMatches) {
        throw new InvalidCredentialsException("Invalid password");
    }

    String token =
            jwtService.generateToken(
                    user.getEmail(), user.getRole().name() );

    return new LoginResponse(token);
}
}