package com.digisene;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Client {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        //IVehicule vehicle = context.getBean(Car.class);
        Traveler traveler = context.getBean(Traveler.class);

        traveler.startJourney();
    }
}
