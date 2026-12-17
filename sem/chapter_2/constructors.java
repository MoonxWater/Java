class Student { // default constructor provided by java
    int age;

    public static void main(String[] args) {
        Student s = new Student();
        System.out.println(s.age);
    }
}

class Student1 { // no parameter constructor. if you write a constructor, java wont use the default one anymore
    int age;

    Student1() {
        age = 18;
    }

    public static void main(String[] args) {
        Student1 s = new Student1();
        System.out.println(s.age);
    }
}

class Student2 { // parameterised constructor.
    String name;
    int age;

    Student2(String n, int a) {
        name = n;
        age = a;
    }

    public static void main(String[] args) {
        Student2 s1 = new Student2("Ali", 20);
        Student2 s2 = new Student2("Sara", 19);

        System.out.println(s1.name + " " + s1.age);
        System.out.println(s2.name + " " + s2.age);
    }
}

class Student4 {
    String name;
    int age;

    Student4() {
        name = "Unknown";
        age = 0;
    }

    Student4(String n) {
        name = n;
        age = 0;
    }

    Student4(String n, int a) {
        name = n;
        age = a;
    }

    public static void main(String[] args) {
        Student4 s1 = new Student4();
        Student4 s2 = new Student4("Ali");
        Student4 s3 = new Student4("Sara", 20);

        System.out.println(s1.name + s2.name + s3.age);
    }
}