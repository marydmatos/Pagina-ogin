package com.login.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

	@RestController
	@RequestMapping("/api/users")
	public class LoginController {

		@Autowired
		private LoginService loginService;

		@PostMapping("/register")
		public ResponseEntity <? > registerUser(@RequestBody LoginEntity login) {
			if (login.getUsername() == null || login.getPassword() == null) {
				return ResponseEntity.badRequest() .body("Username ou senha ausentes");

	try {
	LoginEntity createdUser = loginService.createUser(login);
	return ResponseEntity.ok(createdUser);
	} catch (RuntimeException e) {
	return ResponseEntity.badRequest().body(e.getMessage());

	@PostMapping("/login")
	public ResponseEntity<String> loginUser(@RequestBody LoginEntity login) {
	if (login.getUsername() == null || login.getPassword() == null) {
	return ResponseEntity.badRequest () .body("Username ou senha ausentes");
	
	return LoginService.login(login.getUsername(), login.getPassword())
									.map(user -> ResponseEntity.ok("Login realizado com sucesso!"))
									.orElse(ResponseEntity.status(401).body("Usuario ou senha incorretos"));
	}
	
	}
	}
			
