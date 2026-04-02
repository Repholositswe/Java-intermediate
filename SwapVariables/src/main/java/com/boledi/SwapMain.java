package com.boledi;

import java.util.Scanner;

public class SwapMain {
    public static void main (String[] args) {
      int a, b, temp;
        System.out.println("Enter 2 values to swap");
        Scanner scanner = new Scanner(System.in);
        a = scanner.nextInt();
        b = scanner.nextInt();

        temp = a;
        a = b ;
        b = temp;

        System.out.println("Value of first variable : " + a);
        System.out.println("Value of second variable : " + b);


    }
}
