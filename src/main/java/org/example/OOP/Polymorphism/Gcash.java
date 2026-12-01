package org.example.OOP.Polymorphism;

public class Gcash implements Payment{

    @Override
    public void applyPayment(String mop) {
        System.out.println("GCASH");
    }

}
