package com.CN.FitFusion.service;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.websocket.server.ServerEndpoint;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.CN.FitFusion.dto.UserDto;
import com.CN.FitFusion.exception.UserNotFoundException;
import com.CN.FitFusion.model.Diet;
import com.CN.FitFusion.model.Exercise;
import com.CN.FitFusion.model.Role;
import com.CN.FitFusion.model.User;
import com.CN.FitFusion.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepository;
	
	

	public void register(UserDto userDto) {
		
		BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();
		String encode = bCryptPasswordEncoder.encode(userDto.getPassword());
		
		User user = new User();
		
		user.setEmail(userDto.getEmail());
		user.setPassword(encode);
		user.setAge(userDto.getAge());
		user.setGender(userDto.getGender());
		user.setContactNo(userDto.getContactNo());
		
		Role role = new Role();
		
		Set<Role> roles = new HashSet();
		
		if(userDto.getUserType() != null) {
            if (userDto.getUserType().equalsIgnoreCase("TRAINER")) {
                role.setRoleName("ROLE_TRAINER");
                roles.add(role);
                user.setRoles(roles);
            } else if (userDto.getUserType().equalsIgnoreCase("ADMIN")) {
                role.setRoleName("ROLE_ADMIN");
                roles.add(role);
                user.setRoles(roles);
            } 
        }
	
		userRepository.save(user);
		
	}

	public List<User> getAllusers() {
				
		return userRepository.findAll();
	}

	public User getUserById(Long id) {
		
		User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found"));
		return user;
	}

	public void update(UserDto userDto, Long id) {
		
		User user = getUserById(id);
		
		BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();
		String encode = bCryptPasswordEncoder.encode(userDto.getPassword());
		
		
		user.setEmail(userDto.getEmail());
		user.setPassword(encode);
		user.setAge(userDto.getAge());
		user.setContactNo(userDto.getContactNo());
		
		userRepository.save(user);
		
	}

	public void delete(Long id) {
		
		userRepository.deleteById(id);
	}

	public List<Exercise> getAllExercisesByUserId(Long id) {
		
		User user = getUserById(id);
		
		List<Exercise> listOfExercise = user.getExerciseList();
		
		return listOfExercise;
	}

	public List<Diet> getAllDietByUserId(Long id) {
		
		User user = getUserById(id);
		
		List<Diet> listOfDiet = user.getDiets();
		
		return listOfDiet;
	}
	
	

	

}
