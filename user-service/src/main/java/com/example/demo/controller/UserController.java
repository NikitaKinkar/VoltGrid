package com.example.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

	private final UserService userService;

	public UserController(UserService userService) {
		super();
		this.userService = userService;
	}
	
	@PostMapping
	public ResponseEntity<?> AddUser(@RequestBody User user)
	{
		User user1=userService.AddUser(user);
		return new ResponseEntity<>(user1,HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<User>> getAllUser()
	{
		List<User> user=userService.getAllUser();
		return ResponseEntity.ok(user);
	}
	
	@GetMapping("{id}")
	public ResponseEntity<?> getUserById(@PathVariable("id") long id)
	{
		User user1=userService.getUserById(id);
		if(user1==null)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User I'd not exists");
		}
		return ResponseEntity.ok(user1);
	}
	
	@PutMapping("{id}")
	public ResponseEntity<?> updateUser(@PathVariable("id") long id,@RequestBody User user)
	{
		user.setId(id);
		User user1 = userService.updateUser(user);
		if(user1==null)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("user I'd Not Found");
		}
		return ResponseEntity.ok(user1);
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<?> deleteUser(@PathVariable("id") long id)
	{
		long status = userService.deleteUser(id);
		if(status==0)
		{
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.noContent().build();
	}
}
