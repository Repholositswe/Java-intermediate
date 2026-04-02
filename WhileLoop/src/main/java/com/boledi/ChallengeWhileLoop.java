package com.boledi;

import java.util.Scanner;

public class ChallengeWhileLoop {
    public static void main(String[] args){
        System.out.println("Enter the number whose factorial is to be calculated");
        Scanner scanner = new Scanner(System.in);
        int x = scanner.nextInt();
        int factorial =1, i = 1;
        while (x >= i){
            factorial  = factorial * i;
            i++;
        }System.out.println("Factorial is: " + factorial);
    }
}
