package com.test;

import org.springframework.stereotype.Component;

@Component
public class Jio implements Sim{
	@Override
	 public void sim() {
		System.out.println("jio sim...");
	}
}
