package org.example.OOP.Abstraction;

public class CarServiceImp implements CarService{



    @Override
    public void start() {
        System.out.println("Car is running");
    }

    @Override
    public void stop() {
        System.out.println("Car is stopped");
    }
}
