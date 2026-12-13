package com.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       ApplicationContext context=new AnnotationConfigApplicationContext(Myconfig.class);
       Mobile mobile=context.getBean(Mobile.class);
       mobile.mobile();
    		   
	}

}
