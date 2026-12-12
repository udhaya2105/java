package com.task;

import org.springframework.stereotype.Component;

@Component
public class CreditCardPayment implements Payment {
public void makePayment(){
	System.out.println("CreditCardPayment....");
}
}
