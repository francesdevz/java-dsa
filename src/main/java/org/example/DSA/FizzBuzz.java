package org.example.DSA;

public class FizzBuzz {

    private Integer value;

    public FizzBuzz(Integer value) {
        this.value = value;
    }

    public void printFizzBuzz() {
        for(int i = 1; i <= this.value; i++) {
            if(i % 3 == 0) System.out.println("Fizz");
            else if(i % 5 == 0) System.out.println("Buzz");
            else if(i % 3 == 0 && i % 5 == 0) System.out.println("FizzBuzz");
            else System.out.println(i);
        }
    }

}
