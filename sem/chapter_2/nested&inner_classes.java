// static nested class
class Outer { // declared using the static keyword inside the outer class
    static int x = 10;

    static class Nested {
        void display() {
            System.out.println(x);
        }
    }

    public static void main(String[] args) { // notice how its obj is made
        Outer.Nested obj = new Outer.Nested();
        obj.display();
    }
}


// Inner class (non-static nested class)
class Outer2 { // an inner class is created without the static keyword
    int x = 10;

    class Inner {
        void display() {
            System.out.println(x);
        }
    }

    public static void main(String[] args) { // notice how we create the obj
        Outer2 obj = new Outer2();

        Outer2.Inner in = obj.new Inner();

        in.display();
    }
}


//Local inner class
/*
A local inner class is declared inside a method or a block.
*/
class Outer3 {
    void display() { // notice how the class is actually inside the method

        class Local {
            void show() {
                System.out.println("Local inner class");
            }
        }

        Local obj = new Local();
        obj.show();
    }

    public static void main(String[] args) {
        new Outer3().display();
    }
}


// Anonymous inner class
/*
An anonymous inner class is a class without a name. It is generally used when we need a one-time implementation of a class or interface.
*/
abstract class Animal {
    abstract void sound();
}

class Main {
    public static void main(String[] args) {

        Animal a = new Animal() { // this is the anonymous subclass. one-time; without name
            void sound() {
                System.out.println("Dog barks");
            }
        };

        a.sound();
    }
}