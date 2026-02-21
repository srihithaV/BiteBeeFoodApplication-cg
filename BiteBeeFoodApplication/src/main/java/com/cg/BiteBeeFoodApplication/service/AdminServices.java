package com.cg.BiteBeeFoodApplication.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.BiteBeeFoodApplication.entity.Admin;
import com.cg.BiteBeeFoodApplication.entity.User;
import com.cg.BiteBeeFoodApplication.repository.AdminRepository;
@Service
public class AdminServices {
	@Autowired
AdminRepository repo;

	public void addAdmin(com.cg.BiteBeeFoodApplication.entity.Admin admin)
	{
		this.repo.save(admin);
	}
	public void delete(int id)
	{
		this.repo.deleteById(id);
	}
	public List<Admin>getAll()
	{
		 List<Admin> admins=(List<Admin>)this.repo.findAll();
		 return admins;
	}
	public Admin getAdmin(int id)
	{
		Admin admin=this.repo.findById(id).get();
		return admin;
	}

	public void update(Admin admin,int id)
	{
		for(Admin ad:getAll())  //use normal update code or for each loop
		{
			if(ad.getAdminId()==id)
			{
				this.repo.save(admin);
			}
		}
	}
	public boolean validateAdminCredentials(String email,String password)
	{
		Admin admin=repo.findByAdminEmail(email);
		if(admin!=null && admin.getAdminPassword().equals(password))
		{
			return true;
		}
		return false;
	}
	

	
	
	
	
	
	
	
//	public List<Admin> getAllAdmins()
//	{
//		List<Admin> list=repo.findAll();
//		return list;
//	}
//	
//	public Admin getAdmin(int id)
//	{
//		Admin admin=repo.findById(id).get();
//		return admin;
//	}
//	
//	public Admin getAdminByEmail(String email)
//	{
//		return repo.findByAdminEmail(email);
//		
//	}
//	
//	public void addAdmin(Admin admin)
//	{
//		repo.save(admin);
//	}
//	
//	public void updateAdmin(Admin admin, int id)
//	{
//		admin.setAdminId(id);
//		repo.save(admin);
//	}
//	
//	public void deleteAdmin(int id)
//	{
//
//		repo.deleteById(id);   // deleting by id
//	}
}
