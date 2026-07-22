package backend.controller;

import backend.dto.RegisterRequest;
import backend.entity.User;
import backend.service.UserService;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import backend.dto.LoginRequest;
import backend.dto.LoginResponse;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest request) {
        return userService.register(request);
    }

    @PostMapping("/login")
    public LoginResponse  login(@RequestBody LoginRequest request) {
    return userService.login(request);
   }

   
 @GetMapping("/profile")
    public String profile() {
        return "Protected Profile";
    }
@GetMapping("/owner")
@PreAuthorize("hasRole('OWNER')")
public String ownerDashboard() {
    return "Owner Dashboard";
}
}