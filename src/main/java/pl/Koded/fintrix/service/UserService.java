package pl.Koded.fintrix.service;

import io.jsonwebtoken.Claims;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pl.Koded.fintrix.JwtUtil;
import pl.Koded.fintrix.dto.LoginDto;
import pl.Koded.fintrix.dto.UserDto;
import pl.Koded.fintrix.exception.UserLoginException;
import pl.Koded.fintrix.exception.UserRegistrationException;
import pl.Koded.fintrix.model.User;
import pl.Koded.fintrix.repository.UserRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public void registerUser(UserDto userDto) {
        if (userRepository.findByUsername(userDto.getUsername()).isPresent()) {
            throw new UserRegistrationException("Username is already taken");
        }
        if (userRepository.findByEmail(userDto.getEmail()).isPresent()) {
            throw new UserRegistrationException("Email already registered");
        }

        User user = new User();
        user.setUsername(userDto.getUsername());
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword());
        user.setFirstName(userDto.getFirstName());
        user.setLastName(userDto.getLastName());

        if (userDto.getDateOfBirth() != null) {
            user.setDateOfBirth(LocalDate.parse(userDto.getDateOfBirth()));
        }

        userRepository.save(user);
    }

    public String loginUser(LoginDto loginDto) {
        User user = userRepository.findByUsername(loginDto.getUsername()).orElseThrow(() -> new UserLoginException("User not found"));

        if (!user.getPassword().equals(loginDto.getPassword())) {
            throw new UserLoginException("Invalid Password");
        }

        user.setLastLogin(LocalDateTime.now());
        userRepository.save(user);

        return JwtUtil.generateToken(user.getId(), user.getUsername());
    }

    public User getUserFromToken(String token) {
        Claims claims = JwtUtil.validateToken(token);
        Long userId = claims.get("userId", Long.class);
        return userRepository.findById(userId).orElseThrow(() -> new UserLoginException("User not found"));
    }

    public User save(User user) {
        return userRepository.save(user);
    }

}
