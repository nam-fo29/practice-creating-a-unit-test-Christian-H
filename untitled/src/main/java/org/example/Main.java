package org.example;

import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        int yearsLeft = calculateYearsUntil100(age);

        System.out.print("You have " + yearsLeft + " until you are 100.");

    }

    public static int calculateYearsUntil100(int age) {
        return 100 - age;
    }
}