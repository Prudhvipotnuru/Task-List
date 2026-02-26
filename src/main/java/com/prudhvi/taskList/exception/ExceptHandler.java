package com.prudhvi.taskList.exception;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ExceptHandler {

	@ExceptionHandler(value = Exception.class)
	public String error() {
		return "error";
	}
}
