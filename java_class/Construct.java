package java_class;

/*
There are three types of constructors in java:
1. no args constructor: no arguments are given
    eg: void A() {
    
    }
2. parameterized constructor: arguments are given
    eg: void A(int a) {
    
    }

3. Default constructor: when no constructor is made, the compiler will itself create a constructor
*/

/*
Copy constructor: used to copy one object's values to another object
*/

class A {
    int a;
    float b;

    A (int x, float y) {
        this.a = x;
        this.b = y;
    }

    A (A s) {
        this.a = s.a;
        this.b = s.b;
    }
}

public class Construct {
    public static void main(String[] args) {
    A t = new A(10, 10.5f);
    A t2 = new A(t);
    
    System.out.println(t2.a + " " + t2.b);

    }
}
