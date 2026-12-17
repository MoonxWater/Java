class Animal {
    static void sound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {
    static void sound() {
        System.out.println("Dog sound");
    }
}

class Main {
    public static void main(String[] args) {
        Animal a = new Dog();
        a.sound(); 
    }
}