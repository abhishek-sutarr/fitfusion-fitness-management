package com.CN.FitFusion.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.CN.FitFusion.dto.UserDto;
import com.CN.FitFusion.model.Diet;
import com.CN.FitFusion.model.Exercise;
import com.CN.FitFusion.model.User;
import com.CN.FitFusion.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	
	
	@GetMapping("/all")
	@ResponseStatus(HttpStatus.OK)
	@PreAuthorize("hasRole('ADMIN')")
	public List<User> getAllUsers()
	{
		return userService.getAllusers();
	}
	
	@GetMapping("/{id}")
	@ResponseStatus(HttpStatus.OK)
	@PreAuthorize("hasRole('ADMIN')")
	public User getUserById(@PathVariable Long id)
	{
		return userService.getUserById(id);
	}
	
	@PutMapping("/{id}")
	@ResponseStatus(HttpStatus.OK)
	@PreAuthorize("hasRole('ADMIN')")
	public void update(@RequestBody UserDto userDto, @PathVariable Long id)
	{
		 userService.update(userDto,id);
	}
	
	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.OK)
	@PreAuthorize("hasRole('ADMIN')")
	public void delete(@PathVariable Long id)
	{
		userService.delete(id);
	}
	
	@GetMapping("/exercise/{id}")
	@ResponseStatus(HttpStatus.OK)
	@PreAuthorize("hasRole('CUSTOMER')")
	public List<Exercise> getAllExercisesByUserId(@PathVariable Long id)
	{
		return userService.getAllExercisesByUserId(id);
	}
	
	@GetMapping("/diet/{id}")
	@ResponseStatus(HttpStatus.OK)
	@PreAuthorize("hasRole('CUSTOMER')")
	public List<Diet> getAllDietByUserId(@PathVariable Long id)
	{
		return userService.getAllDietByUserId(id);
	}
	
	@PostMapping("/register")
	@ResponseStatus(HttpStatus.CREATED)
	public void register(@RequestBody UserDto userDto)
	{
		userService.register(userDto);
	}
	

}
