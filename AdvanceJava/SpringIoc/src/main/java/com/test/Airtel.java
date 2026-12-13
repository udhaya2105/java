package com.test;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Airtel implements Sim{
	@Override
   public void sim() {
	   System.out.println("Airtel sim...");
   }
}
