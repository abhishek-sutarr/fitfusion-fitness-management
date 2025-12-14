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

import com.CN.FitFusion.dto.DietDto;
import com.CN.FitFusion.model.Diet;
import com.CN.FitFusion.repository.DietRepository;
import com.CN.FitFusion.service.DietService;

@RestController
@RequestMapping("/diet")
public class DietController {
	
/*• GET “/diet/all”: 
 * This API lets a trainer fetch all diets. It returns an OK response status.

 • GET “/diet/{id}” (@PathVariable Long id): 
 This API allows a trainer to fetch a diet by its ID. It returns an OK response status.

 • POST “/diet/create/{userId}” (@RequestBody DietDto dietDto, @PathVariable Long userId): 
 This API allows a trainer to create a diet for a user using the user’s ID. 
 It returns a CREATED response status.

 • PUT “/diet/{id}” (@RequestBody DietDto dietDto, @PathVariable Long id): 
 This API allows a trainer to update a diet by its ID. 
 It returns an OK response status.

 • DELETE “/diet/{id}” (@PathVariable Long id): 
 This API allows a trainer to delete a diet by its ID. 
 It returns an OK response status.*/
	@Autowired
	private DietService dietService;
	
	
	@GetMapping("/all")
	@ResponseStatus(HttpStatus.OK)
	@PreAuthorize("hasRole('TRAINER')")
	public List<Diet> getAllDiets()
	{
		return dietService.getAllDiet();
	}
	
	@GetMapping("/{id}")
	@ResponseStatus(HttpStatus.OK)
	@PreAuthorize("hasRole('TRAINER')")
	public Diet getDietById(@PathVariable Long id)
	{
		return dietService.getDietById(id);
	}
	
	@PostMapping("/create/{userId}")
	@ResponseStatus(HttpStatus.CREATED)
	@PreAuthorize("hasRole('TRAINER')")
	public void create(@RequestBody DietDto dietDto, @PathVariable Long userId)
	{
		dietService.create(dietDto,userId);
	}
	
	@PutMapping("/{id}")
	@ResponseStatus(HttpStatus.OK)
	@PreAuthorize("hasRole('TRAINER')")
	public void update(@RequestBody DietDto dietDto, @PathVariable Long id)
	{
		dietService.update(dietDto,id);
	}
	
	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.OK)
	@PreAuthorize("hasRole('TRAINER')")
	public void deleteById(@PathVariable Long id)
	{
		dietService.deleteById(id);
	}
	
}
