package com.CN.FitFusion.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CN.FitFusion.dto.ExerciseDto;
import com.CN.FitFusion.exception.ExerciseNotFoundException;
import com.CN.FitFusion.exception.UserNotFoundException;
import com.CN.FitFusion.model.Exercise;
import com.CN.FitFusion.model.User;
import com.CN.FitFusion.repository.ExerciseRepository;
import com.CN.FitFusion.repository.UserRepository;

@Service
public class ExerciseService {
	
	@Autowired
	private ExerciseRepository exerciseRepository;
	
	@Autowired
	private UserRepository userRepository;
	

	public List<Exercise> getAllExercise() {
		
		return exerciseRepository.findAll();
	}

	public Exercise getExerciseById(Long id) {
		
		Exercise exercise = exerciseRepository.findById(id).orElseThrow(() -> new ExerciseNotFoundException("Exercise Not Found"));
		return exercise;
	}

	public void create(ExerciseDto exerciseDto, Long userId) {
		
		Exercise exercise = new Exercise();
		
		exercise.setName(exerciseDto.getName());
		exercise.setDescription(exerciseDto.getDescription());
		exercise.setReps(exerciseDto.getReps());
		exercise.setSets(exerciseDto.getSets());
		
		User user = userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException("User not found"));
		
//		List<Exercise> list = user.getExerciseList();
//		list.add(exercise);
//		
//		user.setExerciseList(list);
		exercise.setUser(user);
		exerciseRepository.save(exercise);
//		userRepository.save(user);
			
	}

	public void update(ExerciseDto exerciseDto, Long id) {
		
		Exercise exercise = getExerciseById(id);
		
		exercise.setName(exerciseDto.getName());
		exercise.setDescription(exerciseDto.getDescription());
		exercise.setReps(exerciseDto.getReps());
		exercise.setSets(exerciseDto.getSets());
		
		exerciseRepository.save(exercise);
		
	}

	public void delete(Long id) {
		
		exerciseRepository.deleteById(id);
		
	}
	
	
	
	

}
