package com.task;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Order {
	@Autowired
    Payment payment;
	Order(Payment payment) {
	this.payment=payment;
	}
    public void order() {
    	payment.makePayment();
    }

}
