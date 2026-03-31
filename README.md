# Zoo Simulator: Specialized Sounds (JavaBasics_Task_289_V0.1)

## 📖 Description
In a dynamic simulation environment, different entities must react to the same trigger with unique behaviors. This project demonstrates **Method Overriding** using a Zoo Simulator example. While the base `Animal` class provides a generic `makeSound()` implementation, the `Dog` subclass redefines this behavior to produce a specific "Woof!". By using the `@Override` annotation, we ensure the compiler validates that the method signature exactly matches the one in the superclass, preventing subtle bugs during development.

## 📋 Requirements Compliance
- **Superclass Template**: Defined a base `Animal` class with a default `makeSound()` method.
- **Method Overriding**: Specialized the behavior in the `Dog` class to output a custom string.
- **Compiler Safety**: Applied the `@Override` annotation to verify the correctness of the inherited method's signature.
- **Polymorphic Foundation**: Established the basis for treating different animals through a single method call.
- **Clean Architecture**: Separated the domain logic from the `ZooLauncherApp` entry point.

## 🚀 Architectural Stack
- Java 8+ (Inheritance, Method Overriding, Annotations)

## 🏗️ Implementation Details
- **Animal**: The superclass representing the general concept of a sound-producing creature.
- **Dog**: The subclass that provides the specific barking implementation.
- **ZooLauncherApp**: The bootstrap class that initiates the simulation.

## 📋 Expected result
```text
Woof!
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_289/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── Animal.java
    │                 ├── Dog.java
    │                 └── ZooLauncherApp.java
    ├── TASK.md
    ├── THEORY.md    
    └── README.md

Code
```java
package com.yurii.pavlenko;

public class ZooLauncherApp {

    public static void main(String[] args) {

        Dog dog = new Dog();

        dog.makeSound();
    }
}
```
```java
package com.yurii.pavlenko;

public class Animal {

    public void makeSound() {
        System.out.println("Some animal sound");
    }
}
```
```java
package com.yurii.pavlenko;

public class Dog extends Animal {

    @Override
    public void makeSound() {
        System.out.println("Woof!");
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
