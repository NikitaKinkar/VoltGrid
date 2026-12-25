package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.User;

public interface UserService {

	public User AddUser(User user);
	public User getUserById(long id);
	public User updateUser(User user);
	public long deleteUser(long id);
	public List<User> getAllUser();
}
