/*
Abstract Classes and Abstract Methods in Java
An abstract class is like a partially completed blueprint. It defines what its child classes must do, while leaving some details for them to implement.

For example, every animal eats, but different animals make different sounds. We can define eat() once and require each animal to provide its own makeSound().

1. Abstract class
An abstract class is a class declared using the abstract keyword. It cannot be instantiated directly and may contain both abstract and non-abstract methods.

2. Abstract method
An abstract method is a method declared without a body. Its implementation is provided by a concrete child class.

*/

abstract class Animal {

    abstract void makeSound();

    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal {

    @Override
    void makeSound() {
        System.out.println("Bark");
    }
}

class Main {
    public static void main(String[] args) {

        Dog d = new Dog();

        d.makeSound();
        d.eat();
    }
}