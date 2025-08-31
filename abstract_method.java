
abstract class Animal {
    abstract void makeSound();

    void sleep() {
        System.out.println("Animal is sleeping.");
    }
}

class Dog extends Animal {

    void makeSound() {
        System.out.println("Dog barks.");
    }
}

class Cat extends Animal {

    void makeSound() {
        System.out.println("Cat meows.");
    }
}

public class abstract_method {
    public static void main(String[] args) {
        Dog dog = new Dog();
        Cat cat = new Cat();

        dog.makeSound();
        cat.makeSound();

        dog.sleep();
        cat.sleep();
    }
}
