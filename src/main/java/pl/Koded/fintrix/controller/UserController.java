package pl.Koded.fintrix.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.Koded.fintrix.dto.UserDto;
import pl.Koded.fintrix.dto.UserResponseDto;
import pl.Koded.fintrix.exception.UserLoginException;
import pl.Koded.fintrix.model.User;
import pl.Koded.fintrix.service.UserService;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static pl.Koded.fintrix.JwtUtil.extractToken;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> me(@PathVariable Long id, @RequestHeader("Authorization") String authHeader) {
        if(!authHeader.startsWith("Bearer ")) {
            throw new UserLoginException("Invalid token");
        }
        String token = extractToken(authHeader);
        User user = userService.getUserFromToken(token);
        if (!user.getId().equals(id)) {
            throw new UserLoginException("User token and id mismatch");
        }
        UserResponseDto userResponseDto = new UserResponseDto(user.getId(), user.getUsername(), user.getEmail(), user.getFirstName(), user.getLastName(), user.getDateOfBirth(), user.getCreatedAt(), user.getLastLogin(), user.getUpdatedAt());
        return ResponseEntity.ok(userResponseDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDto> updateUser(@PathVariable Long id, @RequestBody UserDto userDto, @RequestHeader("Authorization") String authHeader) {
        if(!authHeader.startsWith("Bearer ")) {
            throw new UserLoginException("Invalid token");
        }
        String token = extractToken(authHeader);
        User user = userService.getUserFromToken(token);

        if (!user.getId().equals(id)) {
            throw new UserLoginException("User token and id mismatch");
        }

        if (userDto.getFirstName() != null) user.setFirstName(userDto.getFirstName());
        if (userDto.getLastName() != null) user.setLastName(userDto.getLastName());
        if (userDto.getEmail() != null) user.setEmail(userDto.getEmail());
        if (userDto.getDateOfBirth() != null) user.setDateOfBirth(LocalDate.parse(userDto.getDateOfBirth()));

        user.setUpdatedAt(LocalDateTime.now());

        User updatedUser = userService.save(user);

        UserResponseDto userResponseDto = new UserResponseDto(updatedUser.getId(), updatedUser.getUsername(), updatedUser.getEmail(), updatedUser.getFirstName(), updatedUser.getLastName(), updatedUser.getDateOfBirth(), updatedUser.getCreatedAt(), updatedUser.getLastLogin(), updatedUser.getUpdatedAt());
        return ResponseEntity.ok(userResponseDto);
    }

}
