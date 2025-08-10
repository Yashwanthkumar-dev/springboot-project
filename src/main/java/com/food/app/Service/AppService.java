package com.food.app.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.food.app.Model.UserEntity;
import com.food.app.Repository.UserRepository;

@Service
public class AppService {
	@Autowired
	private UserRepository userrepository;

//	save all new user data
	public UserEntity saveAllUser(UserEntity details) {
		return userrepository.save(details);
	}

// view all users data
	public List<UserEntity> viewAllUser() {
		return userrepository.findAll();
	}

//	view user by using the id
	public UserEntity viewUserById(Long id) {
		return userrepository.findById(id).orElseThrow(() -> new RuntimeException("User id is not found"));
	}

//	delete all user data's 
	public void deleteAllUserDatas() {
		userrepository.deleteAll();
	}

//	delete  user data by id
	public void deleteUserDataById(Long id) {
		userrepository.deleteById(id);
	}

//	update user data by using id and details
	public UserEntity updateAllUserData(Long id, UserEntity details) {
		UserEntity UserDetails = userrepository.findById(id)
				.orElseThrow(() -> new RuntimeException("User id is not found"));
		UserDetails.setUserName(details.getUserName());
		UserDetails.setPhoneNumber(details.getPhoneNumber());
		UserDetails.setPassWord(details.getPassWord());
		UserDetails.seteMail(details.geteMail());
		return userrepository.save(UserDetails);
	}
}