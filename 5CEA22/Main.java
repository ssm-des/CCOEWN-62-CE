// Parent class (Super class)
class Animal {
    void eat() {
        System.out.println("Animals eat food");
    }
}

// Child class (Sub class) inheriting from Animal
class Dog extends Animal {
    void bark() {
        System.out.println("Dog barks");
    }
}

// Main class to run the program
public class Main {
    public static void main(String[] args) {
        Dog d = new Dog();
        
        // Calling methods from both parent and child class
        d.eat();   // inherited method
        d.bark();  // method of Dog class
    }
}
