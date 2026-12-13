package com.test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Mobile {


@Autowired
Sim sim;
public Mobile(Sim sim) {
	this.sim=sim;
}
void mobile() {
	sim.sim();
}
}
