package com.personal_project.digital_wallet.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;



@Entity
@Table(name="wallets")
public class Wallet {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@Column(precision=19,scale=4)
	private BigDecimal balance;
	
	private String currency;
	
	private String status;
	
	@CreationTimestamp
	private LocalDateTime createdAt;
	
	
	@OneToOne
	@JoinColumn(name="user_id")
	private User user;

	//Constructor 
	//All field Constructor
	public Wallet(long id, BigDecimal balance, String currency, String status, LocalDateTime createdAt, User user) {
		super();
		this.id = id;
		this.balance = balance;
		this.currency = currency;
		this.status = status;
		this.createdAt = createdAt;
		this.user = user;
	}

	//No args constructor
	public Wallet() {
		
	}
	
	
	//Getter & Setter
	public long getId() {
		return id;
	}




	public void setId(long id) {
		this.id = id;
	}


	public BigDecimal getBalance() {
		return balance;
	}


	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}


	public String getCurrency() {
		return currency;
	}


	public void setCurrency(String currency) {
		this.currency = currency;
	}


	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}


	public LocalDateTime getCreatedAt() {
		return createdAt;
	}


	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}


	public User getUser() {
		return user;
	}


	public void setUser(User user) {
		this.user = user;
	}

	
	
}
