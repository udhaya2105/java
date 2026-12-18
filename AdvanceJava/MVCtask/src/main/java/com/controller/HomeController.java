package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
@Controller
public class HomeController  {
	@RequestMapping("/task")
	//@ResponseBody
	public String home(Model model) {
		model.addAttribute("h1","Emp_id");
		model.addAttribute("h2","Emp_Name");
		model.addAttribute("h3","Salary");
		model.addAttribute("h4","Organization");
		model.addAttribute("h5","Role");
		model.addAttribute("h6","login_Time");
		model.addAttribute("h7","logout_Time");
		model.addAttribute("h8","Address");
		
		model.addAttribute("a1",1);
		model.addAttribute("a2","Udhaya");
		model.addAttribute("a3",35000);
		model.addAttribute("a4","TCS");
		model.addAttribute("a5","Java Developer");
		model.addAttribute("a6","10:00 AM");
		model.addAttribute("a7","06:00 PM");
		model.addAttribute("a8","Chennai");
       
		model.addAttribute("b1",2);
		model.addAttribute("b2","Jestin");
		model.addAttribute("b3",50000);
		model.addAttribute("b4","Bluechip");
		model.addAttribute("b5","Software Developer");
		model.addAttribute("b6","10:00 AM");
		model.addAttribute("b7","6:30 PM");
		model.addAttribute("b8","Kudlu Gate");
		
		model.addAttribute("c1",3);
		model.addAttribute("c2","Aathi");
		model.addAttribute("c3",45000);
		model.addAttribute("c4","Wipro");
		model.addAttribute("c5","Developer");
		model.addAttribute("c6","09:00 AM");
		model.addAttribute("c7","6:00 PM");
		model.addAttribute("c8","Bangalore");
       
		model.addAttribute("d1",4);
		model.addAttribute("d2","Mahish");
		model.addAttribute("d3",50000);
		model.addAttribute("d4","Infosys");
		model.addAttribute("d5","UI/UX Designer");
		model.addAttribute("d6","10:00 AM");
		model.addAttribute("d7","6:30 PM");
		model.addAttribute("d8","Mumbai");
		
		model.addAttribute("e1",5);
		model.addAttribute("e2","kani");
		model.addAttribute("e3",40000);
		model.addAttribute("e4","Accenture");
		model.addAttribute("e5","Software Developer");
		model.addAttribute("e6","9:30 AM");
		model.addAttribute("e7","6:00 PM");
		model.addAttribute("e8","Chennai");
		                                                                 
		model.addAttribute("f1",6);
		model.addAttribute("f2","Raja");
		model.addAttribute("f3",30000);
		model.addAttribute("f4","Wipro");
		model.addAttribute("f5","Software Developer");
		model.addAttribute("f6","9:00 AM");
		model.addAttribute("f7","6:00 PM");
		model.addAttribute("f8","Chennai");
		
		model.addAttribute("g1",7);
		model.addAttribute("g2","Bhavani");
		model.addAttribute("g3",45000);
		model.addAttribute("g4","Zoho");
		model.addAttribute("g5","Software Developer");
		model.addAttribute("g6","9:30 AM");
		model.addAttribute("g7","6:00 PM");
		model.addAttribute("g8","Chennai");
		
		model.addAttribute("i1",8);
		model.addAttribute("i2","Kabilan");
		model.addAttribute("i3",40000);
		model.addAttribute("i4","Google");
		model.addAttribute("i5","Manager");
		model.addAttribute("i6","9:30 AM");
		model.addAttribute("i7","6:00 PM");
		model.addAttribute("i8","Mumbai");
		
		model.addAttribute("j1",9);
		model.addAttribute("j2","Karan");
		model.addAttribute("j3",50000);
		model.addAttribute("j4","HCL");
		model.addAttribute("j5","Software Engineer");
		model.addAttribute("j6","9:00 AM");
		model.addAttribute("j7","5:00 PM");
		model.addAttribute("j8","Chennai");
		
		model.addAttribute("k1",10);
		model.addAttribute("k2","Sathya");
		model.addAttribute("k3",40000);
		model.addAttribute("k4","Accenture");
		model.addAttribute("k5","Cloud Engineer");
		model.addAttribute("k6","9:30 AM");
		model.addAttribute("k7","6:00 PM");
		model.addAttribute("k8","Bangalore");
		return "task";
	}
}
