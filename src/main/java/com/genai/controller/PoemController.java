package com.genai.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;


import com.genai.model.HaikuRequest;
import com.genai.service.PoemService;

@Controller
public class PoemController {
	
	@Autowired
	private PoemService poemService;
	
	
	/**
	 * Get the form to display the haiku generator. 
	 * Initializes an empty HaikuRequest object to bind form data.
	 * @param model
	 * @return
	 */
	@GetMapping("/poem")
	public String getInfo(Model model) {
		HaikuRequest haikuRequest= new HaikuRequest();
		model.addAttribute("haikuRequest", haikuRequest);
		return "haiku_generator";
	}
	
	/**
	 * Handle form submission to generate a haiku based on the provided topic.
	 * Uses the PoemService to generate the haiku and updates the model with the result.
	 * @param haikuRequest
	 * @param model
	 * @return
	 */
	@PostMapping("/generate-haiku")
	public String generateHaiku(@ModelAttribute HaikuRequest haikuRequest, Model model) {
		String haiku = poemService.generateHaiku(haikuRequest.getTopic());
		haikuRequest.setHaiku(haiku);
		model.addAttribute("haikuRequest", haikuRequest);
		return "haiku_generator";
	}
}
