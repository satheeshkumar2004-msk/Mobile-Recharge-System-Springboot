package com.mobilerecharge.repository;

import com.mobilerecharge.model.Recharge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * RechargeRepository — replaces FileHandler's recharge read/write logic.
 * Spring Data JPA generates all CRUD operations automatically.
 */
@Repository
public interface RechargeRepository extends JpaRepository<Recharge, String> {

    // Replaces: filtering recharges list by phoneNumber (viewUserTransactionHistory)
    List<Recharge> findByPhoneNumber(String phoneNumber);
}
