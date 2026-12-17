public class intro {
    public static void main(String[] args) {
        System.out.println("Hello World");
    }
}


class Calculator {
    // method overloading

    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        Calculator c = new Calculator();

        System.out.println(c.add(2, 3));
        System.out.println(c.add(2, 3, 4));
        System.out.println(c.add(2.5, 3.5));
    }
}

class Answer { // return either an int or null using the wrapper Integer which can hold an int as well as null
    static Integer generateAnswer(boolean exists) {
        if (exists) {
            return 42;
        } else {
            return null;
        }
    }

    public static void main(String[] args) {
        Integer ans = generateAnswer(true);

        if (ans != null) {
            System.out.println("Answer: " + ans);
        } else {
            System.out.println("Answer does not exist");
        }
    }
}