package com.test.employee.Controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.test.employee.Entity.User;
import com.test.employee.Service.Userservice;
import com.test.employee.Service.Userservices;
@RestController
@RequestMapping("/users")
@CrossOrigin("*")
public class Usercontroller {
	@Autowired
	private Userservices service;
	public Usercontroller(Userservices service) {
		this.service=service;
	}
	@PostMapping
	public User saveUser(@RequestBody User user) {
		return service.saveUser(user);
	}
    @GetMapping
    public List<User>getAllUsers(){
    	return service.getAllUsers();
    }
    @GetMapping ("/{id}")
    public User getUserById(@PathVariable Long id) {
    	return service.getUserById(id);
    }
    @PutMapping ("/{id}")
    public User updateUser(@PathVariable Long id,@RequestBody User user) {
    	return service.updateUser(id, user);
    }
    @DeleteMapping
    public String delectUserAll() {
    	service.deleteAllUser();
    	return "user deleted successfull";
    }
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        service.deleteUser(id);
        return "User deleted successfully";
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User loginRequest) {
        try {
            User user = service.login(loginRequest.getEmail(), loginRequest.getPassword());
            user.setPassword(null); // hash-a response-la anuppakoodathu
            return ResponseEntity.ok(user);
        } catch (RuntimeException e) {
            return ResponseEntity.status(401).body(e.getMessage());
        }
    }
}

   
    

    


