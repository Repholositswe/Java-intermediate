package com.boledi;

import java.util.Scanner;

public class DoWhileChallenge {
    public static void main(String[] args){
        int input = 0;
        do{
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter first number");
        int a = scanner.nextInt();
        System.out.println("Please enter second number");
        int b = scanner.nextInt();
        System.out.println("sum: " + (a + b) );
        System.out.println("Enter 1 to continue, to exit enter anything else");
        input = scanner.nextInt();
        }
        while ( input == 1);
    }
}
