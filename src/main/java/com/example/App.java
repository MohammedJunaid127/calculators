package com.example;
public class App {
    public static void main(String[] args) {
        System.out.println(“Usage: java –jar target/calculator.jar <num1> <operator> <num2>”);
        System.out.println("=== Simple Calculator ===");
        double num1 = Double.parseDouble(args[0]);
        char operator = args[1].charAt(0);
        double num2 = Double.parseDouble(args[2]);
        double result;
        switch (operator) {
            case '+':
                result = num1 + num2;
                System.out.println("Result = " + result);
                break;
            case '-':
                result = num1 - num2;
                System.out.println("Result = " + result);
                break;
            case 'x':
                result = num1 * num2;
                System.out.println("Result = " + result);
                break;
            case '/':
                if (num2 != 0) {
                    result = num1 / num2;
                    System.out.println("Result = " + result);
                } else {
                    System.out.println("Error: Division by zero is not allowed.");
                }
                break;
            default:
                System.out.println("Invalid operator!");
        }
    }
}
