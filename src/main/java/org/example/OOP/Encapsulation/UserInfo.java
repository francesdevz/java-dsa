package org.example.OOP.Encapsulation;

/*
* This is encapsul
* */
public class UserInfo {

    private String name;
    private String address;
    private int age;
    private char gender;

    UserInfo(String name, String address, int age, char gender) {
        this.name = name;
        this.address = address;
        this.age = age;
        this.gender = gender;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public int getAge() {
        return age;
    }

    public char getGender() {
        return gender;
    }
}
