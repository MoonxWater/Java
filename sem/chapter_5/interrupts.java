package sem.chapter_5;

class MyThread extends Thread {
    public void run() {
        System.out.println("Thread with sleep is running!");

        try {
            sleep(5000);
        } catch(InterruptedException e) {
            System.out.println("Thread Interrupted Inside!");
        }
        System.out.println("Thread with sleep Done!");
    }
}

class InterruptMain {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        Thread t2 = new Thread(() -> {
            System.out.println("Thread without sleep is running!!");
            System.out.println("Thread without sleep done!!");
        });

        try {
            t1.start();
            System.out.println("first start");
            t2.start();
            System.out.println("second start");


            System.out.println("about to enter first join");
            t1.interrupt();
            t1.join();
            System.out.println("first join");
            t2.join();
            System.out.println("second join");
        } catch (InterruptedException e ) {
            System.out.println("Thread Interrupted Outside!");
        }

        System.out.println("All Threads done!!");
    }
}