package sem.chapter_5;

class Counter {
    int cnt;

    synchronized void increment() { // sync method. simple to write
        cnt++;
    }

    void decrement() {
        synchronized (this) { // sunc block. more control
            cnt--;
        }
    }
}

class Main {
    public static void main(String[] args) {
        Counter c = new Counter();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                c.increment();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                c.decrement();
            }
        });

        try {
            t1.start();
            t2.start();
    
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println("Thread Interrupted!!");
        }

        System.out.println(c.cnt);

    }
}