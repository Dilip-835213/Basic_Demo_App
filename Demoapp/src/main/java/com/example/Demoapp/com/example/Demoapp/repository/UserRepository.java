package com.example.Demoapp.com.example.Demoapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Demoapp.com.example.Demoapp.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{
	
	public User save(User user);
	
	public User findByUsername(String username);

}
