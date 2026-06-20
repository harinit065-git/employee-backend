package com.test.employee.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.test.employee.Entity.User;
import com.test.employee.Repository.UserRepository;

import java.util.*;
@Service
public class Userservice implements Userservices{
	private UserRepository repository;
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	public Userservice(UserRepository repository, PasswordEncoder passwordEncoder) {
		this.repository = repository;
		this.passwordEncoder = passwordEncoder;
	}
	
	public User saveUser(User user) {
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		return repository.save(user);
	}
		
	public List <User> getAllUser(){
			return repository.findAll(); 
	}
			
	public User getUserById(Long id) {
			return repository.findById(id).orElse(null);
			}
	public User updateUser(Long id,User user){
			User existing=repository.findById(id).orElse(null);
			if(existing !=null) {
			existing.setFirstName(user.getFirstName());
			existing.setLastName(user.getLastName());
			existing.setEmail(user.getEmail());
			existing.setPhone(user.getPhone());
		    existing .setState(user.getState());
			existing.setCity(user.getCity());
			existing.setArea(user.getArea());
			existing.setPincode(user.getPincode());
			
			return repository.save(existing);
			}
			return null;
	}
			public List<User> getAllUsers(){
			 return repository.findAll();
			}
			@Override
			public void deleteUser(Long id) {
			repository.deleteById(id);
			}
			@Override
			public void deleteAllUser() {
			repository.deleteAll();
		
	}

		
			
			@Override
			public User login(String email, String password) {
			    User user = repository.findByEmail(email)
			            .orElseThrow(() -> new RuntimeException("Invalid email or password"));
			    if (!passwordEncoder.matches(password, user.getPassword())) {
			        throw new RuntimeException("Invalid email or password");
			    }
			    return user;
			}

}
