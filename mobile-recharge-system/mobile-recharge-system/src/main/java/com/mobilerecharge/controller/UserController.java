package com.mobilerecharge.controller;

import com.mobilerecharge.model.User;
import com.mobilerecharge.service.RechargeService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * UserController — REST API endpoints for User operations.
 *
 * Maps original Main.java menu options to REST endpoints:
 *   Option 1 → POST   /api/users          (Add User)
 *   Option 2 → GET    /api/users          (View All Users)
 *   Option 3 → GET    /api/users/{phone}  (Search User by Phone)
 */
@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final RechargeService phoneService;

    public UserController(RechargeService phoneService) {
        this.phoneService = phoneService;
    }

    /**
     * Add User — Menu Option 1
     * POST /api/users
     * Body: { "name": "...", "phoneNumber": "...", "balance": 500.0 }
     */
    @PostMapping
    public ResponseEntity<User> addUser(@Valid @RequestBody AddUserRequest request) {
        User user = phoneService.addUser(
                request.name(),
                request.phoneNumber(),
                request.balance()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }

    /**
     * View All Users — Menu Option 2
     * GET /api/users
     */
    @GetMapping
    public ResponseEntity<List<User>> viewAllUsers() {
        return ResponseEntity.ok(phoneService.viewAllUsers());
    }

    /**
     * Search User by Phone — Menu Option 3
     * GET /api/users/{phoneNumber}
     */
    @GetMapping("/{phoneNumber}")
    public ResponseEntity<User> searchUserByPhone(@PathVariable String phoneNumber) {
        User user = phoneService.searchUserByPhone(phoneNumber);
        return ResponseEntity.ok(user);
    }

    // --- Request DTO (replaces Scanner input) ---
    public record AddUserRequest(
            @NotBlank(message = "Name is required") String name,
            @NotBlank(message = "Phone number is required") String phoneNumber,
            @Min(value = 0, message = "Balance cannot be negative") double balance
    ) {}
}
