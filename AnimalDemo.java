import java.util.Scanner;

public class AnimalDemo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter cat name: ");
        String catName = input.next();
        Cat cat = new Cat(catName);
        cat.makeSound();
        
        System.out.print("Enter dog name: ");
        String dogName = input.next();
        Dog dog = new Dog(dogName);
        dog.makeSound();
        
        input.close();
    }
}

class Animal {
    String name;
    
    Animal(String name) {
        this.name = name;
    }
    
    void makeSound() {
        System.out.println(name + " makes a sound");
    }
}

class Cat extends Animal {
    Cat(String name) {
        super(name);
    }
    
    void makeSound() {
        System.out.println(name + " says Meow");
    }
}

class Dog extends Animal {
    Dog(String name) {
        super(name);
    }
    
    void makeSound() {
        System.out.println(name + " says Woof");
    }
}