package com.example.springboot;


import java.util.List;

import org.apache.catalina.User;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class RequestMappingTest {
	UserService userService = new UserService();
	
	@RequestMapping("/users")
	public String getUsers() {
		return "All users";
	}
	
	@GetMapping("/users/{id}")
	public List<User> getUser(@PathVariable Long id, @RequestParam User user){
		 return userService.getAllUsers();
	}
	
	@PostMapping("/users")
	public String createUser(@RequestParam User user) {
		return userService.saveUser(user);
	}
	
	@PutMapping("/users/{id}")
	public User updateUser(@PathVariable Long id, @RequestParam User user){
		return userService.updateUser(id, user);
	}
	
	
	@DeleteMapping("/users/{id}")
	public String deleteUser(@PathVariable Long id) {
	    userService.delete(id);
	    return "Deleted Successfully";
	}

}


