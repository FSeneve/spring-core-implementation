package com.springcore;

import com.digisene.IVehicule;
import org.springframework.stereotype.Component;


@Component("bike")
public class Bike implements IVehicule {
    @Override
    public void move() {
        System.out.println("Bike is moving...");
    }
}
