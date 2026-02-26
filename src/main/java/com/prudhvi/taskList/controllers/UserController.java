package com.prudhvi.taskList.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.prudhvi.taskList.model.Task;
import com.prudhvi.taskList.model.User;
import com.prudhvi.taskList.repos.UserRepo;

import jakarta.validation.Valid;

@Controller
public class UserController {
	
	@Autowired
	private UserRepo repo;
	
	@GetMapping("/")
	public String loadForm(Model model) {
		User user =new User();
		model.addAttribute("user", user);
		return "form";
	}
	
	@PostMapping("/saveUser")
	public String saveUser(@Valid @ModelAttribute("user") User user,BindingResult bind, Model model) {
		if(bind.hasErrors()) {
			return "form";
		}
		if(!validateUser(user,model)) {
			return "form";
		}
		User u = repo.save(user);
		if(u.getUserId()!=null) {
			model.addAttribute("msg", "User saved");
		}
		return "login";
	}
	
	private boolean validateUser(User user, Model model) {
		List<User> list = repo.findAll();
		for(User u:list) {
			if(u.getEmail().equalsIgnoreCase(user.getEmail())) {
				model.addAttribute("msg", "User with EmailID "+ user.getEmail() +" already exists");
				return false;
			}if(u.getName().equalsIgnoreCase(user.getName())) {
				model.addAttribute("msg", "User with Username "+ user.getName() +" already exists");
				return false;
			}
		}
		return true;
	}

	@PostMapping("/login")
	public String login(@ModelAttribute("user") User user,Model model) {
		User u = repo.findByEmail(user.getEmail());
		if(u==null) {
			model.addAttribute("msg", "User not registered, please register first");
			return "login";
		}
		if(u.getPassword().equals(user.getPassword())) {
			Task task = new Task();
			model.addAttribute("user", u);
			task.setUser(u);
			model.addAttribute("task", task);
			return "taskForm";
		}
		model.addAttribute("msg", "Invalid Email or Invalid password entered");
		return "login";
	}
	
	@GetMapping("/loginPage")
	public String loginPage(Model model) {
		model.addAttribute("user", new User());
		return "login";
	}
}
