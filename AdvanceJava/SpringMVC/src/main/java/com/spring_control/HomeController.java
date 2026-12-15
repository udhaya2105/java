package com.spring_control;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {
@RequestMapping("/home")
@ResponseBody
public String home() {
	return "Spring MVC..!";
}
@RequestMapping("/index")
@ResponseBody
public String index() {
	return "index..!";
}
}
