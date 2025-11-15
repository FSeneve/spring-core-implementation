package com.digisene;

public class Traveler {
    private final IVehicule vehicle;

    public Traveler(IVehicule vehicle){
        this.vehicle = vehicle;
    }

    public void startJourney(){
        vehicle.move();
    }
}
