package com.prudhvi.taskList.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.prudhvi.taskList.model.Task;
import com.prudhvi.taskList.model.User;
import com.prudhvi.taskList.repos.TaskRepo;
import com.prudhvi.taskList.repos.UserRepo;

import jakarta.validation.Valid;

@Controller
public class TaskController {
	
	@Autowired
	private TaskRepo repo;
	
	@Autowired
	private UserRepo urepo;
	
	@PostMapping("/saveTask")
	public String saveTask(@Valid @ModelAttribute Task task,BindingResult res,Model model) {
		if(res.hasErrors()) {
			return "taskForm";
		}
		if(task.getUser()==null) {
			model.addAttribute("user", new User());
			return "login";
		}
		Task t = repo.save(task);
		if(t.getTaskId()!=null) {
			model.addAttribute("msg", "Task added");
		}
		model.addAttribute("task", t);
		model.addAttribute("user", t.getUser());
		return "taskForm";
	}
	
	@GetMapping("/viewTasks/{userId}")
	public String viewTasks(@PathVariable Integer userId,Model model) {
		User user=null;
		if(userId==null) {
			model.addAttribute("user", new User());
			return "login";
		}
		if(userId!=null) {
			Optional<User> option = urepo.findById(userId);
			if(option.isPresent()) {
				user=option.get();
				model.addAttribute("user", user);
			}else {
				model.addAttribute("user", new User());
				return "login";
			}
		}
		List<Task> list = repo.findAllByUserId(userId);
		model.addAttribute("tasks", list);
		model.addAttribute("user", user);
		return "taskList";
	}
	
	@GetMapping("/taskForm/{userId}")
	public String taskForm(@PathVariable Integer userId,Model model) {
		Optional<User> option = urepo.findById(userId);
		if(option.isPresent()) {
			model.addAttribute("user", option.get());
			Task task = new Task();
			task.setUser(option.get());
			model.addAttribute("task", task);
		}else {
			model.addAttribute("user", new User());
			return "login";
		}
		return "taskForm";
	}
}
