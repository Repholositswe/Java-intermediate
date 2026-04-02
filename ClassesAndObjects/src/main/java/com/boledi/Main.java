package com.boledi;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    Car ferrari = new Car();
    ferrari.model = "Ferrari F410";
    ferrari.color = "Red";
    ferrari.seats = 2;
    ferrari.display();

        Car bmw = new Car();
        bmw.model = "M2";
        bmw.color = "Blue";
        bmw.seats = 4;
        bmw.display();
    }
}