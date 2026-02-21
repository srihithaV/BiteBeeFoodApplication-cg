package com.cg.BiteBeeFoodApplication.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.BiteBeeFoodApplication.entity.User;
import com.cg.BiteBeeFoodApplication.repository.UserRepository;
@Service
public class UserServices {
	@Autowired
	UserRepository repo;
public List<User> getAllUser()
{
	List<User> list=repo.findAll();
	return list;
}

public User getUser(int id)
{
	User u=repo.findById(id).get();
	return u;
}

public User getUserByEmail(String email)
{
	return repo.findUserByUemail(email);
	
}

public boolean existsByEmail(String email)
{
	return repo.existsByUemail(email);
}

public void addUser(User u)
{
	repo.save(u);
}

public void updateUser(User user, int id)
{
//	User existing = repo.findById(id).get();
//	existing.setUemail(null);
//	existing.setUname(null);
//	existing.setUnumber(null);  (OR)
	user.setU_id(id);
	repo.save(user);
	
	
}

public void deleteUser(int id)
{
//	User u=repo.findById(id).get();  ==> deletion by user
//	repo.delete(u);   this (or) 
	repo.deleteById(id);   // deleting by id
} 


public boolean validateLoginCredentials(String email, String password) {

    if (email == null || password == null) return false;

    email = email.trim();
    password = password.trim();

    User user = repo.findUserByUemail(email);

    if (user == null) return false;

    return user.getUpassword().equals(password);
}
}
