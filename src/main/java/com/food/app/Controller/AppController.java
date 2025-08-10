package com.food.app.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.food.app.Model.UserEntity;
import com.food.app.Service.AppService;

@RestController
@RequestMapping("/api/v1/app")
@ControllerAdvice
public class AppController {
	@Autowired
	private AppService userservice;

//	view all User data's
	@GetMapping("/view")
	public ResponseEntity<List<UserEntity>> viewAllUserdDatas() {
		return new ResponseEntity<>(userservice.viewAllUser(), HttpStatus.OK);
	}

//	view user data by id
	@GetMapping("/view/{id}")
	public ResponseEntity<UserEntity> viewUserDataById(@PathVariable Long id) {
		try {
			UserEntity userentity = userservice.viewUserById(id);
			return new ResponseEntity<>(userentity, HttpStatus.OK);
		} catch (RuntimeException exception) {
			return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
		}
	}

//	update user data's by id and details
	@PutMapping("/update/{id}")
	public ResponseEntity<UserEntity> updateUserDetails(@PathVariable Long id, @RequestBody UserEntity details) {
		try {
			UserEntity userenity = userservice.updateAllUserData(id, details);
			return new ResponseEntity<>(userenity, HttpStatus.OK);
		} catch (RuntimeException exception) {
			return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);

		}
	}

//	save user data's
	@PostMapping("/save")
	public ResponseEntity<UserEntity> saveAllUserDatas(@RequestBody UserEntity details) {
		return new ResponseEntity<>(userservice.saveAllUser(details), HttpStatus.CREATED);

	}

//	delete user details
	@DeleteMapping("/delete")
	public void deleteAllUsers() {
		userservice.deleteAllUserDatas();
	}

//	delete user details by using id
	@DeleteMapping("/delete/{id}")
	public void deleteUserDetailsById(@PathVariable Long id) {
		userservice.deleteUserDataById(id);
	}
}
