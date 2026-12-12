package com.task;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
public static void main(String[] args) {
	// TODO Auto-generated constructor stub
	ApplicationContext context=new AnnotationConfigApplicationContext(Myconfig.class);
	Order o1=context.getBean(Order.class);
	o1.order();
}
}
