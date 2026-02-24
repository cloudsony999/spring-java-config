package com.example;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    static {
        IO.println("........Loading configuration................");
    }

    AppConfig() {
        IO.println("...............I AM 0 args Cons.....................");
    }
    @Bean
    public Vehicle bike()
    {
        IO.println("I AM BIKE!!!!");
        return new Bike();
    }
    @Bean
    public Vehicle cycle()
    {
        IO.println("I AM CYCLE!!!!");
        return new Cycle();
    }
    @Bean
    public Vehicle car()
    {
        IO.println("I AM CAR!!!!");
        return new Car();
    }
    @Bean
    public TravelAgent travelAgent()
    {
        return new TravelAgent(car());
    }
}
