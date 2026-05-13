package org.example;

/**
 * A simple demo application.
 */
public class Main {
    public static void main(String[] args) {
        Greeter greeter = new Greeter("World");
        System.out.println(greeter.greet());

        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
        }
    }
}
