package com.task;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class UPIPayment implements Payment {
public void makePayment() {
	System.out.println("UPTPayment...");
}
}
