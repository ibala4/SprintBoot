package com.example.springboot;

import java.util.List;

import org.apache.catalina.User;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    public List<User> getAllUsers() {
        return getAllUsers();
    }
    

    public String saveUser(User user) {
        return "User Saved Successfully";
    }


    public User updateUser(Long id, User user) {
        return user;
    }


	public void delete(Long id) {
	System.out.println("Deleted user with id: " + id);
		
	}
}