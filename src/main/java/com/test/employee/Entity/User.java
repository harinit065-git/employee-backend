package com.test.employee.Entity;

import jakarta.persistence.*;

@Entity
@Table(name="users")
public class User {
	
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private Long id;
		@Column(name="firstname")
	    private String firstName;
		@Column(name="lastname")
	    private String lastName;
	    private String email;
	    private String phone;
	    private String city;
	    private String area;
	    private String state;
	    private int pincode;
	    private String password;
	    
	    //constructor
	    public User() {
	    	
	    }
	    	public long getid() {
	    		return id;
	    	}
	    	
	    	public void setid(long id) {
	    		this.id=id;
	    	}
	  

	    public String getFirstName() {
	        return firstName;
	    }

	    public void setFirstName(String firstName) {
	        this.firstName = firstName;
	    }

	    public String getLastName() {
	        return lastName;
	    }

	    public void setLastName(String lastName) {
	        this.lastName = lastName;
	    }

	    public String getEmail() {
	        return email;
	    }

	    public void setEmail(String email) {
	        this.email = email;
	    }

	    public String getPhone() {
	        return phone;
	    }

	    public void setPhone(String phone) {
	        this.phone = phone;
	    }

	    public String getCity() {
	        return city;
	    }

	    public void setCity(String city) {
	        this.city = city;
	    }
	    
	    public String getState() {
	    	return state;
	    	
	    }
	    
	    public void setState(String state) {
	    	this.state = state;
	    }

	    public String getArea() {
	        return area;
	    }

	    public void setArea(String area) {
	        this.area = area;
	    }

	    public int getPincode() {
	        return pincode;
	    }

	    public void setPincode(int pincode) {
	        this.pincode = pincode;
	    }

	    public String getPassword() {
	        return password;
	    }

	    public void setPassword(String password) {
	        this.password = password;
	    }
	
}