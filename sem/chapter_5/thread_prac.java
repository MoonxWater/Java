/*
There are 6 states of a thread
1. New
2. Runnable
3. Blocked
4. Waiting
5. Timed-Waiting
6. Terminated
*/


package sem.chapter_5;

class prac {
    public static void main(String[] args) throws InterruptedException{
        Thread t = new Thread(() -> {
            System.out.println("Thread is running!");
        });

        t.start();
        t.join();

        System.out.println("Thread Done!");
    }
}

class prac2 extends Thread {
    public void run() {
        System.out.println("Thread is running!");
        System.out.println(this.isInterrupted());
        System.out.println(this.getPriority());

        System.out.println("Thread is done!!");
    }
}

class Main1 {
    public static void main(String[] args) throws InterruptedException{
        prac2 p = new prac2();
        p.start();
        p.join();

        System.out.println("Done!");
    }
}