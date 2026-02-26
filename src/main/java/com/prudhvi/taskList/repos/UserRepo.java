package com.prudhvi.taskList.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.prudhvi.taskList.model.User;

public interface UserRepo extends JpaRepository<User, Integer>{

	public User findByEmail(String email);

}
