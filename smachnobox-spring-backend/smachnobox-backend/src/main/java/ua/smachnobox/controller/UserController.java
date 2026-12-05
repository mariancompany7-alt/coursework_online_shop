package ua.smachnobox.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import ua.smachnobox.dto.LoginRequest;
import ua.smachnobox.dto.RegisterRequest;
import ua.smachnobox.model.User;
import ua.smachnobox.model.enums.Role;
import ua.smachnobox.repository.UserRepository;
import ua.smachnobox.security.JwtService;

import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private static final Pattern PASSWORD_REGEX = Pattern.compile("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{6,}$");

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public UserController(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
        String email = (req.email() != null && !req.email().isBlank()) ? req.email().trim() : null;
        String phone = (req.phone() != null && !req.phone().isBlank()) ? req.phone().trim() : null;
        String rawPassword = req.resolvePassword();

        if (email == null && phone == null) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", "Введіть Email або Номер телефону"));
        }
        if (rawPassword == null || rawPassword.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", "Введіть пароль"));
        }
        if (!PASSWORD_REGEX.matcher(rawPassword).matches()) {
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "message", "Пароль надто простий! Має бути від 6 символів, містити велику, малу літеру та цифру."
            ));
        }
        if (email != null && userRepository.existsByEmail(email)) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", "Користувач з таким Email вже існує"));
        }
        if (phone != null && userRepository.existsByPhone(phone)) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", "Користувач з таким Номер телефону вже існує"));
        }

        User user = new User();
        user.setFullName(req.fullName() != null ? req.fullName() : "Користувач");
        user.setEmail(email);
        user.setPhone(phone);
        user.setPasswordHash(passwordEncoder.encode(rawPassword));
        user.setRole(req.role() != null ? req.role() : Role.customer);
        if (req.addresses() != null) {
            user.setAddresses(req.addresses());
        }

        User saved = userRepository.save(user);
        String token = jwtService.generateToken(saved.getId());

        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
            "success", true,
            "token", token,
            "user", saved
        ));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        String email = (req.email() != null && !req.email().isBlank()) ? req.email().trim() : null;
        String phone = (req.phone() != null && !req.phone().isBlank()) ? req.phone().trim() : null;
        String rawPassword = req.resolvePassword();

        if (email == null && phone == null) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", "Введіть Email або Номер телефону"));
        }
        if (rawPassword == null || rawPassword.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", "Введіть пароль"));
        }

        User user = (email != null ? userRepository.findByEmail(email) : userRepository.findByPhone(phone)).orElse(null);
        if (user == null) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", "Користувача не знайдено"));
        }
        if (!passwordEncoder.matches(rawPassword, user.getPasswordHash())) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", "Невірний пароль"));
        }

        String token = jwtService.generateToken(user.getId());
        return ResponseEntity.ok(Map.of(
            "success", true,
            "message", "Вхід успішний!",
            "token", token,
            "user", user
        ));
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userRepository.findAll());
    }
}
