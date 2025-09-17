package pl.Koded.fintrix.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.Koded.fintrix.dto.LoginDto;
import pl.Koded.fintrix.dto.UserDto;
import pl.Koded.fintrix.dto.UserResponseDto;
import pl.Koded.fintrix.exception.UserLoginException;
import pl.Koded.fintrix.model.User;
import pl.Koded.fintrix.service.UserService;

import static pl.Koded.fintrix.JwtUtil.extractToken;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody UserDto userDto) {
        userService.registerUser(userDto);
        return ResponseEntity.ok("User registered successfully!");
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginDto loginDto) {
        String token = userService.loginUser(loginDto);
        return ResponseEntity.ok(token);
    }

    @PostMapping("/me")
    public ResponseEntity<UserResponseDto> me(@RequestHeader("Authorization") String authHeader) {
        if(!authHeader.startsWith("Bearer ")) {
            throw new UserLoginException("Invalid token");
        }
        String token = extractToken(authHeader);
        User user = userService.getUserFromToken(token);
        UserResponseDto userResponseDto = new UserResponseDto(user.getId(), user.getUsername(), user.getEmail(), user.getFirstName(), user.getLastName(), user.getDateOfBirth(), user.getCreatedAt(), user.getLastLogin(), user.getUpdatedAt());
        return ResponseEntity.ok(userResponseDto);
    }
}
