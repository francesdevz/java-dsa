package org.example.OOP.Inheritance;

public class Human {
    private String eyes;
    private String genetics;

    Human() {

    }

    Human(String eyes, String genetics) {
        this.eyes = eyes;
        this.genetics = genetics;
    }

    public void setEyes(String eyes) {
        this.eyes = eyes;
    }

    public void setGenetics(String genetics) {
        this.genetics = genetics;
    }

    public void print(String eyes) {
        System.out.println(this.eyes);
    }

}
