package lab06;

// Shared object with two independent operations
class SharedMethod {
    int a = 0, b = 0;

    // whole method locked
    synchronized void work() {
        for (int i = 0; i < 1000; i++) {
            // non-critical part (does not touch shared data)
            double x = Math.sqrt(i);
        }
        a++;   // critical part
    }
}

class SharedBlock {
    int a = 0, b = 0;
    Object lockA = new Object();
    Object lockB = new Object();

    void workA() {
        for (int i = 0; i < 1000; i++) {
            double x = Math.sqrt(i);  // non-critical, not locked
        }
        synchronized (lockA) {        // only the critical part is locked
            a++;
        }
    }

    void workB() {
        for (int i = 0; i < 1000; i++) {
            double x = Math.sqrt(i);
        }
        synchronized (lockB) {
            b++;
        }
    }
}

public class Lab06_SynchronizedBlock {
    public static void main(String[] args) throws InterruptedException {
        // ---- synchronized method version ----
        SharedMethod sm = new SharedMethod();
        Runnable r1 = () -> {
            for (int i = 0; i < 20000; i++) sm.work();
        };
        long start = System.currentTimeMillis();
        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r1);
        t1.start(); t2.start();
        t1.join(); t2.join();
        long end = System.currentTimeMillis();
        System.out.println("Synchronized method: a = " + sm.a + ", time = " + (end - start) + " ms");

        // ---- synchronized block version ----
        SharedBlock sb = new SharedBlock();
        Runnable r2 = () -> {
            for (int i = 0; i < 20000; i++) sb.workA();
        };
        Runnable r3 = () -> {
            for (int i = 0; i < 20000; i++) sb.workB();
        };
        start = System.currentTimeMillis();
        Thread t3 = new Thread(r2);
        Thread t4 = new Thread(r3);
        t3.start(); t4.start();
        t3.join(); t4.join();
        end = System.currentTimeMillis();
        System.out.println("Synchronized block : a = " + sb.a + ", b = " + sb.b + ", time = " + (end - start) + " ms");

        System.out.println("Both give correct results. The block version locks less code, so threads wait less.");
    }
}
