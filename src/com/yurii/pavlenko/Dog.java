package com.yurii.pavlenko;

/**
 * Represents a dog that provides a specific implementation of an animal sound.
 */
public class Dog extends Animal {

    /**
     * Overrides the generic animal sound with a dog-specific bark.
     * The @Override annotation ensures the method signature is correct.
     */
    @Override
    public void makeSound() {
        System.out.println("Woof!");
    }
}