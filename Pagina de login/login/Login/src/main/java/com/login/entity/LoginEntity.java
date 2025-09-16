package com.login.entity;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
public class LoginEntity {


	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(unique = true, nullable = false)
	private String username;

	@Column(nullable = false)
	private String password;

	public LoginEntity() {}

	public LoginEntity(String username, String password) {
		this. username = username;
		this. password = password;
	}
	public void setId (long id) {
		this. id = id;{
		}
	}
	public String getUsername() {
		return username;
	}
	public String getPassword() {
		return password;
	}
	public void setUsername(String username) {
		this. username = username;
	}
	public void setPassword(String password) {
		this. password = password;
	}
}