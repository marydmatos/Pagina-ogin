package com.login.repository;
	import java.util.Optional;

import org. springframework. data. jpa. repository. JpaRepository;

	public interface LoginRepository extends JpaRepository<LoginEntity, Long> {

		// Buscar usuário pelo username e password
		Optional<LoginEntity> findByUsernameAndPassword(String username, String password);

		// Verificar se já existe username
		Optional<LoginEntity> findByUsername(String username);
	}
	
