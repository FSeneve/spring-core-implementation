package com.digisene;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public IVehicule car () {
        return new Car();
    }

    @Bean
    public IVehicule bike () {
        return new Bike();
    }

    @Bean
    public IVehicule cycle () {
        return new Cycle();
    }

    @Bean
    public Traveler traveler () {
        return new Traveler(cycle());
    }
}
