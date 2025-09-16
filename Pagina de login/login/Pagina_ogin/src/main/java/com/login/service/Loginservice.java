package com.login.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.login.repository.LoginEntity;
import com.login.repository.LoginRepository;

public class Loginservice {
	private LoginRepository LoginRepository;

	public void loginService(LoginRepository loginRepository, com.login.repository.LoginRepository LoginRepository) {
		this.LoginRepository = LoginRepository;
	}

	public List<LoginEntity> getAllUsers() {
		return LoginRepository.findAll();
	}

	public LoginEntity getUserById(Long id) {
		return LoginRepository.findById(id).orElse(null);
	}
	public LoginEntity createUser(LoginEntity loginEntity) {
	}
	return LoginRepository.save(loginEntity);{
	} 
	public void deleteUser(Long id) {
		LoginRepository.deleteById(id);
	}
}
}