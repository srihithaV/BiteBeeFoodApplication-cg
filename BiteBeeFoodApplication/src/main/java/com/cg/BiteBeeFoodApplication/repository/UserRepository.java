package com.cg.BiteBeeFoodApplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cg.BiteBeeFoodApplication.entity.User;
@Repository
public interface UserRepository extends JpaRepository<User,Integer> {
	// apart from the methods provided by JPA, if we want any methods, we need to declare here
	public User findUserByUemail(String email);
	  boolean existsByUemail(String uemail);
}
