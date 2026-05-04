package com.mobilerecharge.service;

import com.mobilerecharge.exception.DuplicatePhoneNumberException;
import com.mobilerecharge.exception.InvalidRechargeAmountException;
import com.mobilerecharge.exception.UserNotFoundException;
import com.mobilerecharge.model.Recharge;
import com.mobilerecharge.model.User;
import com.mobilerecharge.repository.RechargeRepository;
import com.mobilerecharge.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * RechargeService — all original business logic preserved exactly.
 *
 * Changes from original:
 *  - FileHandler.saveUsers() / loadUsers() → userRepository (JPA)
 *  - FileHandler.saveRecharges() / loadRecharges() → rechargeRepository (JPA)
 *  - System.out.println errors → proper exceptions (DuplicatePhoneNumberException, UserNotFoundException)
 *  - In-memory userMap → database query via findByPhoneNumber()
 *  - User ID generation → "U" + (count + 1) — same logic as original
 */
@Service
@Transactional
public class RechargeService {

    private final UserRepository userRepository;
    private final RechargeRepository rechargeRepository;

    public RechargeService(UserRepository userRepository, RechargeRepository rechargeRepository) {
        this.userRepository = userRepository;
        this.rechargeRepository = rechargeRepository;
    }

    /**
     * Add a new user.
     * Original logic: check duplicate phone → generate ID → save user.
     */
    public User addUser(String name, String phoneNumber, double initialBalance) {
        // Original: if (userMap.containsKey(phoneNumber)) → now throws exception
        if (userRepository.existsByPhoneNumber(phoneNumber)) {
            throw new DuplicatePhoneNumberException(phoneNumber);
        }

        // Original: String userId = "U" + (users.size() + 1)
        String userId = "U" + (userRepository.count() + 1);

        User newUser = new User(userId, name, phoneNumber, initialBalance);
        return userRepository.save(newUser);
    }

    /**
     * View all users.
     * Original logic: return full user list.
     */
    @Transactional(readOnly = true)
    public List<User> viewAllUsers() {
        return userRepository.findAll();
    }

    /**
     * Search user by phone number.
     * Original logic: return userMap.get(phoneNumber) or null.
     * Now throws UserNotFoundException instead of returning null.
     */
    @Transactional(readOnly = true)
    public User searchUserByPhone(String phoneNumber) {
        return userRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new UserNotFoundException(phoneNumber));
    }

    /**
     * Perform a recharge on a user's account.
     * Original logic: find user → add amount → create transaction → save both.
     */
    public Recharge performRecharge(String phoneNumber, double amount) {
        // Original: if (user == null) → now throws exception
        User user = userRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new UserNotFoundException(phoneNumber));

        // Extra validation (original relied on Scanner input)
        if (amount <= 0) {
            throw new InvalidRechargeAmountException(amount);
        }

        // Original: user.setBalance(user.getBalance() + amount)
        user.setBalance(user.getBalance() + amount);
        userRepository.save(user);

        // Original: String txId = "TXN" + System.currentTimeMillis()
        String txId = "TXN" + System.currentTimeMillis();
        Recharge recharge = new Recharge(txId, phoneNumber, amount);

        return rechargeRepository.save(recharge);
    }

    /**
     * View all recharge history.
     * Original logic: return full recharges list.
     */
    @Transactional(readOnly = true)
    public List<Recharge> viewRechargeHistory() {
        return rechargeRepository.findAll();
    }

    /**
     * View transaction history for a specific phone number.
     * Original logic: filter recharges list by phoneNumber.
     */
    @Transactional(readOnly = true)
    public List<Recharge> viewUserTransactionHistory(String phoneNumber) {
        // Validate user exists (original just printed "No transactions found" without checking)
        if (!userRepository.existsByPhoneNumber(phoneNumber)) {
            throw new UserNotFoundException(phoneNumber);
        }
        return rechargeRepository.findByPhoneNumber(phoneNumber);
    }
}
