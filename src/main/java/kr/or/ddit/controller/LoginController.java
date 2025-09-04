package kr.or.ddit.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class LoginController {
	
	@Autowired
	BCryptPasswordEncoder bCryptPasswordEncoder;
	
	@GetMapping("/login")
	public String login() {
		
		log.info("java 암호화 -> " + this.bCryptPasswordEncoder.encode("1"));
		
		return "login";
	}
	
	@GetMapping("/main")
	public String main(Authentication authentication, Principal principal) {
		
		if(authentication == null) return "redirect:/login";
		
		String userId = authentication.getName();
		log.info("loginPost -> userId : " + userId);
		
		String userId2 = principal.getName();
		log.info("loginPost -> userId2 : " + userId2);
		
		System.out.println("principal type: " + authentication.getPrincipal().getClass());
		
		return "main/mainAdmin";
	}
	

}
