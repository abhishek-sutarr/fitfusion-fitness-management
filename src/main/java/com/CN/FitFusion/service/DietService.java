package com.CN.FitFusion.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CN.FitFusion.dto.DietDto;
import com.CN.FitFusion.exception.DietNotFoundException;
import com.CN.FitFusion.exception.UserNotFoundException;
import com.CN.FitFusion.model.Diet;
import com.CN.FitFusion.model.User;
import com.CN.FitFusion.repository.DietRepository;
import com.CN.FitFusion.repository.UserRepository;

@Service
public class DietService {
	
	@Autowired
	private DietRepository dietRepository;
	
	@Autowired
    private UserRepository userRepository;
	
   
	public List<Diet> getAllDiet() {
		
		return dietRepository.findAll();
	}


	public Diet getDietById(Long id) {
		
		Diet diet = dietRepository.findById(id).orElseThrow(() -> new DietNotFoundException("Diet not found"));
		return diet;
	}


	public void create(DietDto dietDto, Long id) {
		
	User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found"));
	
	Diet diet = new Diet();
	
	diet.setName(dietDto.getName());
	diet.setDescription(dietDto.getDescription());
	
//	List<Diet> listOfDiet = user.getDiets();
//	listOfDiet.add(diet);
//	
	diet.setUser(user);
	dietRepository.save(diet);
//	userRepository.save(user);
		
	}

	public void update(DietDto dietDto, Long id) {
		
		Diet diet = getDietById(id);
		diet.setName(dietDto.getName());
		diet.setDescription(dietDto.getDescription());
		
		dietRepository.save(diet);
		
	}

	public void deleteById(Long id) {
		
		dietRepository.deleteById(id);
		
	}

}
