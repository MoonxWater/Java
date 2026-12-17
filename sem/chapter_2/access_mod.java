class Student { // Accessible only within the same class.
    private int marks = 90;

    void display() {
        System.out.println(marks);
    }
}


// default access, available within the same package
class Student2 {
    int marks = 90;
}


// protected:
/*
Accessible:
- Within the same class.
- Within the same package.
- In subclasses outside the package, subject to Java's protected-access rules.
*/
class Student3 {
    protected int marks = 90;
}

class Monitor extends Student3 {
    void display() {
        System.out.println(marks);
    }
}


// public
// Accessible from anywhere, provided the class and its containing packages are accessible.
class Student4 {
    public int marks = 90;
}