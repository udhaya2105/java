package com.control;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class homecontroller {
@RequestMapping("/home")
@ResponseBody
public String home() {
	return "Home page...!";
}
@RequestMapping("/index")
@ResponseBody
public String index() {
	return "index page...!";
}
}
