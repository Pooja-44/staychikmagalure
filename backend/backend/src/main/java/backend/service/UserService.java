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

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    public UserService(UserRepository userRepository,
                   PasswordEncoder passwordEncoder) {

    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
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

    public String login(LoginRequest request) 
    {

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

        return "Login successful";
    }
}