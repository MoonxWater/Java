class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

class Main {
    public static void main(String[] args) {
        Dog d = new Dog();
        Cat c = new Cat();

        d.sound();
        c.sound();
    }
}

class Animal2 {
    void sound() {
        System.out.println("Animal sound");
    }
}

class Dog2 extends Animal2 {
    void sound() {
        System.out.println("Bark");
    }
}

class Cat2 extends Animal2 {
    void sound() {
        System.out.println("Meow");
    }
}

class Main2 { // as we can see, the same obj can refer to different child classes because we used the parent class during initialisation
    public static void main(String[] args) {
        Animal2 a;

        a = new Dog2();
        a.sound();

        a = new Cat2();
        a.sound();
    }
}