package com.mobilerecharge.controller;

import com.mobilerecharge.model.Recharge;
import com.mobilerecharge.service.RechargeService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * RechargeController — REST API endpoints for Recharge operations.
 *
 * Maps original Main.java menu options to REST endpoints:
 *   Option 4 → POST /api/recharges                         (Perform Recharge)
 *   Option 5 → GET  /api/recharges                         (View All Recharge History)
 *   Option 6 → GET  /api/recharges/user/{phoneNumber}      (View User Transaction History)
 */
@RestController
@RequestMapping("/api/recharges")
@CrossOrigin(origins = "*")
public class RechargeController {

    private final RechargeService phoneService;

    public RechargeController(RechargeService phoneService) {
        this.phoneService = phoneService;
    }

    /**
     * Perform Recharge — Menu Option 4
     * POST /api/recharges
     * Body: { "phoneNumber": "...", "amount": 200.0 }
     */
    @PostMapping
    public ResponseEntity<RechargeResponse> performRecharge(@Valid @RequestBody RechargeRequest request) {
        Recharge recharge = phoneService.performRecharge(request.phoneNumber(), request.amount());
        // Return updated user balance alongside transaction — same info original printed
        double updatedBalance = phoneService.searchUserByPhone(request.phoneNumber()).getBalance();
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new RechargeResponse("Recharge successful!", recharge, updatedBalance));
    }

    /**
     * View All Recharge History — Menu Option 5
     * GET /api/recharges
     */
    @GetMapping
    public ResponseEntity<List<Recharge>> viewRechargeHistory() {
        return ResponseEntity.ok(phoneService.viewRechargeHistory());
    }

    /**
     * View User Transaction History — Menu Option 6
     * GET /api/recharges/user/{phoneNumber}
     */
    @GetMapping("/user/{phoneNumber}")
    public ResponseEntity<List<Recharge>> viewUserTransactionHistory(@PathVariable String phoneNumber) {
        return ResponseEntity.ok(phoneService.viewUserTransactionHistory(phoneNumber));
    }

    // --- Request / Response DTOs ---

    public record RechargeRequest(
            @NotBlank(message = "Phone number is required") String phoneNumber,
            @Min(value = 1, message = "Amount must be at least 1") double amount
    ) {}

    public record RechargeResponse(
            String message,
            Recharge transaction,
            double updatedBalance
    ) {}
}
