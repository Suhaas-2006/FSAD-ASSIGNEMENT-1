package com.example.dependency_demo;

import org.apache.commons.lang3.StringUtils;

public class App {
    public static void main(String[] args) {

        String text = "hello world";

        // Using dependency method
        String result = StringUtils.capitalize(text);

        System.out.println("Original: " + text);
        System.out.println("Capitalized: " + result);
    }
}