package com.personal_project.digital_wallet.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.personal_project.digital_wallet.model.User;
import com.personal_project.digital_wallet.model.Wallet;
import com.personal_project.digital_wallet.repository.UserRepository;
import com.personal_project.digital_wallet.repository.WalletRepository;

@Service
public class UserService {
	
	private  UserRepository userRepo;
	private  WalletRepository walletRepo;
	private PasswordEncoder passEncoder;
	@Autowired
	UserService(UserRepository userRepo, WalletRepository walletRepo,PasswordEncoder passEncoder
){
		this.userRepo = userRepo;
		this.walletRepo = walletRepo;
		this.passEncoder = passEncoder;

	}
	
	
	
	//Saves user + auto creates a wallet for them.
	
	public User registerUser(User user) {
		
		//Encrypting password before saving in the DB.
		user.setPassword(passEncoder.encode(user.getPassword()));
		
		userRepo.save(user);
		Wallet newWalletForCreatedUser = new Wallet();
		
		newWalletForCreatedUser.setUser(user);
		newWalletForCreatedUser.setBalance(BigDecimal.ZERO);
		newWalletForCreatedUser.setStatus("ACTIVE");
		newWalletForCreatedUser.setCurrency("INR");
		
		walletRepo.save(newWalletForCreatedUser);
		
		return user;
		
		
	}
	
	public User getUserById(Long id) {
		
		User foundedUser = userRepo.findById(id).orElseThrow(()->new RuntimeException("User not found"));
		
		
		return foundedUser;
	}
	
	public List<User> getAllUsers(){
		return userRepo.findAll();
	}
	
}
