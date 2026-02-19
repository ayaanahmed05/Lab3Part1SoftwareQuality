package com.ontariotechu.sofe3980U;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HelloController {

	@GetMapping("/hello") // grabs url whic starts www.somthing.com/hello and runs method under

	// /hello?name=Doe -> param is name, it is not required, if it is missing then it defaults to "World"
	public String home(@RequestParam(name="name", required=false, defaultValue="World") String name, Model model) {
		
		// put the java var name unde rthe html template unde rthe label name
		model.addAttribute("name", name);
		
		return "hello"; // return hello.htlm, not string "hello"
	}
}