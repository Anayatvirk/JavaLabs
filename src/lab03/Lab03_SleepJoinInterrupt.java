package lab03;

class Task1 extends Thread {
    public void run() {
        System.out.println("Task1 started");
        for (int i = 1; i <= 3; i++) {
            System.out.println("Task1 working " + i);
            try {
                Thread.sleep(500); // sleep() delay
            } catch (InterruptedException e) {
                System.out.println("Task1 interrupted");
            }
        }
        System.out.println("Task1 finished");
    }
}

class Task2 extends Thread {
    public void run() {
        System.out.println("Task2 started");
        for (int i = 1; i <= 3; i++) {
            System.out.println("Task2 working " + i);
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                System.out.println("Task2 interrupted");
            }
        }
        System.out.println("Task2 finished");
    }
}

// This thread sleeps for a long time and will be interrupted
class SleepyTask extends Thread {
    public void run() {
        System.out.println("SleepyTask: going to sleep for 10 seconds...");
        try {
            Thread.sleep(10000);
            System.out.println("SleepyTask: woke up normally");
        } catch (InterruptedException e) {
            System.out.println("SleepyTask: I was interrupted while sleeping!");
        }
    }
}

public class Lab03_SleepJoinInterrupt {
    public static void main(String[] args) throws InterruptedException {
        Task1 t1 = new Task1();
        Task2 t2 = new Task2();
        SleepyTask t3 = new SleepyTask();

        t3.start();
        Thread.sleep(1000);       // main waits 1 second
        System.out.println("Main: interrupting SleepyTask");
        t3.interrupt();           // interrupt() wakes the sleeping thread
        t3.join();

        t1.start();
        t1.join();                // main waits until Task1 completes
        System.out.println("Main: Task1 completed, now starting Task2");

        t2.start();
        t2.join();                // main waits until Task2 completes
        System.out.println("Main: all tasks completed");
    }
}
