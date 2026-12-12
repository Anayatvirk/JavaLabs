package lab05;

class Counter {
    int count = 0;

    // WITHOUT synchronization
    void increment() {
        count++;
    }
}

class SafeCounter {
    int count = 0;

    // WITH synchronization
    synchronized void increment() {
        count++;
    }
}

public class Lab05_RaceCondition {
    public static void main(String[] args) throws InterruptedException {
        // ----- Part 1: without synchronization -----
        Counter c = new Counter();
        Runnable r1 = () -> {
            for (int i = 0; i < 100000; i++) {
                c.increment();
            }
        };
        Thread a = new Thread(r1);
        Thread b = new Thread(r1);
        a.start();
        b.start();
        a.join();
        b.join();
        System.out.println("Without synchronization: " + c.count + " (expected 200000)");

        // ----- Part 2: with synchronized method -----
        SafeCounter sc = new SafeCounter();
        Runnable r2 = () -> {
            for (int i = 0; i < 100000; i++) {
                sc.increment();
            }
        };
        Thread x = new Thread(r2);
        Thread y = new Thread(r2);
        x.start();
        y.start();
        x.join();
        y.join();
        System.out.println("With synchronization   : " + sc.count + " (expected 200000)");
    }
}
