package com.personal_project.digital_wallet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.personal_project.digital_wallet.model.User;

public interface UserRepository extends JpaRepository<User,Long>{

}
