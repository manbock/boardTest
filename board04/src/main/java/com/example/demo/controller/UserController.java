package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.dto.UserDto;
import com.example.demo.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@GetMapping("/")
	public String root() {
		return "login";
	}
	
	//로그인
	@PostMapping("/login")
	public String login(@RequestParam("username") String username,
						@RequestParam("password") String password,
						HttpSession session,
						Model model
			) {
		UserDto user = userService.login(username, password);
		if(user != null) {
			session.setAttribute("loginUser", user);
			return "redirect:/board/list";
		}else {
			model.addAttribute("error","아이디 비밀번호가 일치하지 않습니다.");
			return "login";
		}
	}
	
	//회원가입페이지 이동
	@GetMapping("/register")
	public String registerPage() {
		return "register";
	}
	
	//회원가입 처리
	@PostMapping("/register")
	public String register(UserDto user) {
		userService.register(user);
		return "redirect:/";
	}
	
	
	
	
	
}
