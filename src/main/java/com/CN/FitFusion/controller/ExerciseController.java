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

import com.CN.FitFusion.dto.ExerciseDto;
import com.CN.FitFusion.model.Exercise;
import com.CN.FitFusion.service.ExerciseService;

@RestController
@RequestMapping("/exercise")
public class ExerciseController {
	
	/*
	• GET “/exercise/all”: This API lets a trainer fetch all exercises.
	 It returns an OK response status.

    • GET “/exercise/{id}” (@PathVariable Long id): 
    This API lets a trainer fetch an exercise by its ID.
     It returns an OK response status.

    • POST “/exercise/create/{userId}” 
    (@RequestBody ExerciseDto exerciseDto, @PathVariable Long userId):
This API allows a trainer to create an exercise for a user by using the user’s ID. 
It returns a CREATED response status.

    • PUT “/exercise/{id}” (@RequestBody ExerciseDto exerciseDto, @PathVariable Long id): 
    This API allows a trainer to update an exercise by its ID. 
    It returns an OK response status.

    • DELETE “/exercise/{id}” (@PathVariable Long id): 
    This API allows a trainer to delete an exercise by its ID. 
    It returns an OK response status.*/
	@Autowired
	private ExerciseService exerciseService;
	
	
	
	@GetMapping("/all")
	@ResponseStatus(HttpStatus.OK)
	@PreAuthorize("hasRole('TRAINER')")
	public List<Exercise> getAllExercise()
	{
		return exerciseService.getAllExercise();
	}
	
	@GetMapping("/{id}")
	@ResponseStatus(HttpStatus.OK)
	@PreAuthorize("hasRole('TRAINER')")
	public Exercise getExerciseById(@PathVariable Long id)
	{
		return exerciseService.getExerciseById(id);
	}
	
	@PostMapping("/create/{userId}")
	@ResponseStatus(HttpStatus.CREATED)
	@PreAuthorize("hasRole('TRAINER')")
	public void create(@RequestBody ExerciseDto exerciseDto, @PathVariable Long userId)
	{
		exerciseService.create(exerciseDto,userId);
	}
	
	@PutMapping("/{id}")
	@ResponseStatus(HttpStatus.OK)
	@PreAuthorize("hasRole('TRAINER')")
	public void update(@RequestBody ExerciseDto exerciseDto, @PathVariable Long id)
	{
		exerciseService.update(exerciseDto,id);
	}
	
	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.OK)
	@PreAuthorize("hasRole('TRAINER')")
	public void deleteById(@PathVariable Long id)
	{
		exerciseService.delete(id);
	}
	
	

}
