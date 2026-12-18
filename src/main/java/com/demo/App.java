package com.demo;

public class App {

    // Average of two numbers
    public double averageTwoNumbers(double a, double b) {
        return (a + b) / 2;
    }

    // Average of three numbers
    public double averageThreeNumbers(double a, double b, double c) {
        return (a + b + c) / 3;
    }

    public static void main(String[] args) {

        App obj = new App();

        System.out.println("Average of two numbers = "
                + obj.averageTwoNumbers(10, 20));

        System.out.println("Average of three numbers = "
                + obj.averageThreeNumbers(10, 20, 30));
    }
}