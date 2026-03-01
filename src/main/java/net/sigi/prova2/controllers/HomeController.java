package net.sigi.prova2.controllers;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

	@GetMapping("/hello")
	public String sayHello() {
		return "Cia strunz";
	}
	
	@GetMapping("/")
	public String home(Model model) {
		model.addAttribute("message", "Benvenuto, Strunz");
		return "home";
	}
}
