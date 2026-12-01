package org.example.OOP.Polymorphism;

public class BDO implements Payment{

    @Override
    public void applyPayment(String mop) {
        System.out.println("BDO");
    }

}
