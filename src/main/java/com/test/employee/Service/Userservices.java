package com.test.employee.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.test.employee.Entity.User;

@Service
public interface Userservices {
	
	User login(String email, String password);
	User saveUser(User user);

	List<User> getAllUsers();
	
	User getUserById(Long id);
	
	User updateUser(Long id, User user);

	void deleteUser(Long id);
	void deleteAllUser();

}
