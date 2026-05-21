package com.personal_project.digital_wallet.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.personal_project.digital_wallet.model.Wallet;

public interface WalletRepository extends JpaRepository<Wallet,Long> {
	
	Optional<Wallet> findByUserId(Long userId);

}
