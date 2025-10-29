package com.cts.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class WebController {
	@GetMapping("/welcomeu")
	public ModelAndView getResponse() {
		ModelAndView  mv = new ModelAndView();
		mv.addObject("title", "This is message");
		mv.setViewName("index");
		return mv;
	}

}
