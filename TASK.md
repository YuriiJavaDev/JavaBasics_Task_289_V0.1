### You're developing an exciting zoo simulator where each animal makes its own unique sound.

#### - Start by creating a base Animal class, which will contain a public void makeSound() method that prints "Some animal sound" to the screen. This will be the default sound for every animal.

#### - Now it's time for one of the zoo's most popular inhabitants—the dog. Create a Dog class that inherits from Animal. Dogs, of course, bark! So, you need to override the makeSound() method in the Dog class so that it prints "Woof!" For best practice and to help the compiler check the correctness of your override, be sure to use the @Override annotation before the method.

#### - In your main method, create a Dog object and then ask it to make a sound by calling the makeSound() method. Your simulator should reliably play "Woof!"

```java
// Zoo Simulator: Demonstration of Inheritance and Method Overriding
public class ZooLauncherApp {
    
public static void main(String[] args) {
    // Create a dog and ask it to sound
    Dog dog = new Dog();
    dog.makeSound(); // Should output "Woof!"
    }
}
```
