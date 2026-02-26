package com.prudhvi.taskList.model;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Data
@Table(name="users")
public class User {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer userId;
	@NotBlank
	@Column(unique=true)
	private String name;
	@NotBlank
	@Column(unique=true)
	private String email;
	@NotBlank
	private String password;
	@NotNull
	private String gender;
	@NotNull
	private LocalDate dob;
	
	@OneToMany(mappedBy = "user",cascade = CascadeType.ALL)
	private List<Task> tasks;
	
	@Override
	public String toString() {
	    return "User{id=" + userId + ", name='" + name + "'}"; // Don't include tasks collection!
	}
}
