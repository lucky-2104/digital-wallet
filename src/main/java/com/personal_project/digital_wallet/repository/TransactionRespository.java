package com.personal_project.digital_wallet.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.personal_project.digital_wallet.model.Transaction;
import com.personal_project.digital_wallet.model.Wallet;

public interface TransactionRespository extends JpaRepository<Transaction,Long> {

	List<Transaction> findAllByWallet(Wallet wallet);
}
