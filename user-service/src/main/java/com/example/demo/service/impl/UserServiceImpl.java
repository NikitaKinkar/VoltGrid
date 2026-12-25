package com.example.demo.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;

@Service
public class UserServiceImpl implements UserService {

	private final UserRepository userRepo;
	
	public UserServiceImpl(UserRepository userRepo) {
		super();
		this.userRepo = userRepo;
	}

	@Override
	public User AddUser(User user) {
	
		return userRepo.save(user);
	}

	@Override
	public User getUserById(long id) {

		return userRepo.findById(id).orElse(null);
	}

	@Override
	public User updateUser(User user) {
		if(userRepo.existsById(user.getId()))
		{
			return userRepo.save(user);
		}
		return null;
	}

	@Override
	public long deleteUser(long id) {
		if(userRepo.existsById(id))
		{
			userRepo.deleteById(id);
			return 1;
		}
		return 0;
	}

	@Override
	public List<User> getAllUser() {
		return userRepo.findAll();
	}

}
