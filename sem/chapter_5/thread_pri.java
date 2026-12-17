package sem.chapter_5;

class Priority {
    public static void main(String[] args) {
        Thread t1 = new Thread();
        Thread t2 = new Thread();

        System.out.println(t1.getPriority());
        System.out.println(t2.getPriority());

        t1.setPriority(Thread.MAX_PRIORITY);
        t2.setPriority(Thread.MIN_PRIORITY);
        
        t1.start();
        t2.start();
        
        try {
        t1.join();
        t2.join();
        } catch (InterruptedException e) {
            System.out.println("Thread Interrupted");
        }

        Thread t3 = new Thread();
        Thread t4 = new Thread();
        
        t3.setPriority(2);
        t4.setPriority(9);

        t3.start();
        t4.start();

        try {
            t3.join();
            t3.join();
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted");
        }

        System.out.println("All Threads done");
    }
}