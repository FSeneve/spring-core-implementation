package com.springcore;

import com.digisene.IVehicule;
import org.springframework.stereotype.Component;

@Component("car")
public class Car implements IVehicule {
    @Override
    public void move(){
        System.out.println("Car is moving...");
    }
}
