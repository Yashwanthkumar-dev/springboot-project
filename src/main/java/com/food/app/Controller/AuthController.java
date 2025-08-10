package com.food.app.Controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.food.app.Model.UserEntity;
import com.food.app.Repository.UserRepository;
import com.food.app.Service.AppService;

@RestController

public class AuthController {
	@Autowired
	private AppService userservice;
	@Autowired
	private UserRepository userrepository;

	@PostMapping("/register")
	public ResponseEntity<String> registrationUser(@RequestBody Map<String, String> body) {
		String email = body.get("email");
		String password = body.get("password");
		if (userrepository.findByEmail(email).isPresent()) {
			return new ResponseEntity<>("Email is already found", HttpStatus.CONFLICT);
		}
		UserEntity user = UserEntity.Builder().build().eMail(email).passWord(password).build();
		userservice.saveAllUser(user);
	}

	@PostMapping("/login")
	public String Login(@RequestBody Map<String, String> body) {
		return "";
	}
}
