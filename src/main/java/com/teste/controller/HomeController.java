package com.teste.controller;

import com.teste.service.DoceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private DoceService doceService;
	
	
	@GetMapping({"/", "/index"})
	public String home() {
	    return "index";
	}

	@GetMapping("/about")
	public String about() {
	    return "about";
	}



	@GetMapping("/order")
	public String order() {
	    return "order";
	}
	
	@GetMapping("/contact")
	public String contact() {
	    return "contact";
	}
	
	@GetMapping("/candy")
	public String candy(Model model) {
	    model.addAttribute("doces", doceService.findAll());
	    return "candy";
	}



	}
