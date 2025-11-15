package com.springcore;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("traveler")
public class Traveler {


    private final IVehicle vehicle;

    @Autowired
    public Traveler(@Qualifier("bike") IVehicle vehicle) {
        this.vehicle = vehicle;
    }


    public void startJourney(){
        vehicle.move();
    }
}
