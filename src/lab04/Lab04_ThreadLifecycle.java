package lab04;

class WorkerThread extends Thread {
    public void run() {
        System.out.println("Worker running, state = " + getState());
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            System.out.println(e);
        }
        System.out.println("Worker finishing");
    }
}

class DaemonTask extends Thread {
    public void run() {
        // daemon thread runs in background; it stops when all user threads end
        while (true) {
            System.out.println("Daemon thread is running in background...");
            try {
                Thread.sleep(400);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

public class Lab04_ThreadLifecycle {
    public static void main(String[] args) throws InterruptedException {
        // ---- Thread states ----
        WorkerThread t = new WorkerThread();
        System.out.println("After creating  : " + t.getState());  // NEW

        t.start();
        System.out.println("After start()   : " + t.getState());  // RUNNABLE

        Thread.sleep(300);
        System.out.println("While sleeping  : " + t.getState());  // TIMED_WAITING

        t.join();
        System.out.println("After completion: " + t.getState());  // TERMINATED

        // ---- Priorities ----
        Thread low = new Thread(() -> System.out.println("Low priority thread"));
        Thread high = new Thread(() -> System.out.println("High priority thread"));
        low.setPriority(Thread.MIN_PRIORITY);   // 1
        high.setPriority(Thread.MAX_PRIORITY);  // 10
        System.out.println("Low priority  = " + low.getPriority());
        System.out.println("High priority = " + high.getPriority());
        low.start();
        high.start();
        low.join();
        high.join();

        // ---- Daemon thread ----
        DaemonTask d = new DaemonTask();
        d.setDaemon(true);   // must be called before start()
        System.out.println("Is daemon? " + d.isDaemon());
        d.start();

        Thread.sleep(1500);
        System.out.println("Main ends. Daemon thread will stop automatically.");
    }
}
