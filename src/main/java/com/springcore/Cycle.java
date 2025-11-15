package com.springcore;

import com.digisene.IVehicule;
import org.springframework.stereotype.Component;

@Component("cycle")
public class Cycle implements IVehicule {
    @Override
    public void move() {
        System.out.println("Cycle is moving...");
    }
}
