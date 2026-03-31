package com.yurii.pavlenko;

/**
 * Main entry point for the zoo simulation.
 */
public class ZooLauncherApp {

    public static void main(String[] args) {
        // Create an instance of the specialized Dog class
        Dog dog = new Dog();

        // Call the overridden method to hear the specific sound
        dog.makeSound();
    }
}