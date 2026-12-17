//write a program to reverse a number

public class test {
    void rev_num(int num) {
        int res = 0;

        while (num != 0) {
            int tail = num % 10;
            res = res * 10 + tail;
            num /= 10 ;
        }

        System.out.println("reverse number is " + res);
    }
    public static void main(String[] args) {
        test obj = new test();
        obj.rev_num(912);
    }
}