class Vehicle {
    int speed = 100;

    void start() {
        System.out.println("Vehicle started");
    }
}

class Car extends Vehicle {
    void display() {
        System.out.println("Speed: " + speed);
    }
}

class Main {
    public static void main(String[] args) {
        Car c = new Car();

        c.start();    // Inherited method
        c.display();  // Car's own method
    }
}

// types of inheritance

class A { // single inheritance
    void show() {
        System.out.println("Class A");
    }
}

class B extends A {
}

class AA { } // multilevel inheritance
class BB extends AA { }
class CC extends BB { }


class AAA { } // hierarchical inheritance
class BBB extends AAA { }
class CCC extends AAA { }

// the below can be achieved through interfaces
// class C extends A, B { } // multiple inheritance -> Compilation error


// there is a fifth one called hybrid inheritance
/*
A combination of two or more inheritance types.

Java does not support hybrid inheritance through classes alone, but it can be achieved using interfaces.
*/



// super keyword

class O { // access parent class var
    int x = 10;
}

class P extends O {
    int x = 20;

    void display() {
        System.out.println(x);
        System.out.println(super.x);
    }
}

class OO { // access parent class methods
    void show() {
        System.out.println("Parent method");
    }
}

class PP extends OO {
    void show() {
        super.show();
        System.out.println("Child method");
    }
}

class OOO {
    OOO() {
        System.out.println("Parent constructor");
    }
}

class PPP extends OOO {
    PPP() {
        super();
        System.out.println("Child constructor");
    }
}