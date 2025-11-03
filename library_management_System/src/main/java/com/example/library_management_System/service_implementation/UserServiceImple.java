package com.example.library_management_System.service_implementation;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.library_management_System.entity.Profile;
import com.example.library_management_System.entity.User;
import com.example.library_management_System.repository.UserRepository;
import com.example.library_management_System.service.UserService;

@Service
public class UserServiceImple implements UserService {

	@Autowired
	private UserRepository userRepository;

	@Override
	public User saveUser(User user) {
		return userRepository.save(user);
	}

	@Override
	public List<User> getAllUsers() {
		return userRepository.findAll();
	}

	@Override
	public User getUserById(long id) {
		return userRepository.findById(id)
				.orElseThrow(()->new RuntimeException("User with "+id+" not Found"));
	}

	@Override
	public User updateUser(long id, User updatedUser) {
		Optional<User> optionalUser = userRepository.findById(id);
        if (optionalUser.isEmpty()) {
            throw new RuntimeException("User not found with ID " + id);
        }

        User existingUser = optionalUser.get();
        existingUser.setName(updatedUser.getName());
   
        if (existingUser.getProfile() != null && updatedUser.getProfile() != null) {
            Profile existingProfile = existingUser.getProfile();
            Profile newProfile = updatedUser.getProfile();

            existingProfile.setEmail(newProfile.getEmail());
            existingProfile.setPhoneNumber(newProfile.getPhoneNumber());
            existingProfile.setAddress(newProfile.getAddress());
        }
        return userRepository.save(existingUser);
	}

	@Override
	public void deleteUser(long id) {
		userRepository.deleteById(id);
	}
}
