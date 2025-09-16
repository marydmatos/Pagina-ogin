package com.login.service;

import java.util.List;
import java.util.Optional;

import com.login.entity.LoginEntity;
import com.login.repository.LoginRepository;

public class Service {

	@Service
	private final LoginRepository loginRepository;

	public LoginService(LoginRepository loginRepository) {
	this. loginRepository = loginRepository;
	}

	public List<LoginEntity> getAllUsers() {
	return loginRepository. findAll();
	}
	public LoginEntity getUserById(Long id) {
	return loginRepository. findById(id).orElse(null);
	
	public LoginEntity createUser(LoginEntity loginEntity) {
		
	}
	if (loginRepository. findByUsername(loginEntity.getUsername()).isPresent()) {
	throw new RuntimeException("Username ja existe");

	return loginRepository.save(loginEntity);

	public Optional<LoginEntity> login(String username, String password) {
	return loginRepository. findByUsernameAndPassword(username, password);

	public void deleteUser(Long id) {
	loginRepository.deleteById(id);

	}
	}