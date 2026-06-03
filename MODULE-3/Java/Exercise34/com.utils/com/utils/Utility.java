package com.utils;

// helper class providing utility methods for other modules
public class Utility {

    // wraps a message with decorative brackets
    public static String formatMessage(String msg) {
        return "[ " + msg + " ]";
    }

    // adds two integers and returns the result
    public static int addNumbers(int a, int b) {
        return a + b;
    }

    // checks if a number is even
    public static boolean isEvenNumber(int number) {
        return number % 2 == 0;
    }

    // reverses a string
    public static String reverseString(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }
        return new StringBuilder(input).reverse().toString();
    }
}
