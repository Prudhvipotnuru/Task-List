package com.prudhvi.taskList.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.prudhvi.taskList.model.Task;

public interface TaskRepo extends JpaRepository<Task, Integer>{

	@Query(value = "Select * from tasks where user_user_id=:userId",nativeQuery = true)
	public List<Task> findAllByUserId(Integer userId);
}
