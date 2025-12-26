package com.cloudfy.controller;

import com.cloudfy.model.User;
import com.cloudfy.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	@Autowired
	private AuthService authService;

	@PostMapping("/register")
	public Map<String, Object> register(@RequestBody User u) {
		Map<String, Object> res = new HashMap<>();
		try {
			User saved = authService.register(u);
			res.put("success", true);
			res.put("userId", saved.getId());
			res.put("name", saved.getName());
		} catch (Exception ex) {
			res.put("success", false);
			res.put("message", ex.getMessage());
		}
		return res;
	}

	@PostMapping("/login")
	public Map<String, Object> login(@RequestBody Map<String, String> body) {
		String phone = body.get("phoneNumber");
		String pass = body.get("password");
		Map<String, Object> res = new HashMap<>();
		User u = authService.login(phone, pass);
		if (u == null) {
			res.put("success", false);
			res.put("message", "Invalid credentials");
		} else {
			res.put("success", true);
			res.put("userId", u.getId());
			res.put("name", u.getName());
		}
		return res;
	}
}