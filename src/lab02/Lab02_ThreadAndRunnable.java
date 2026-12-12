package lab02;

// Task 1: extending Thread class
class MyThread extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() + " (Thread class) : " + i);
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

// Task 2: implementing Runnable interface
class MyRunnable implements Runnable {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() + " (Runnable) : " + i);
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

public class Lab02_ThreadAndRunnable {
    public static void main(String[] args) {
        System.out.println("Main thread name: " + Thread.currentThread().getName());

        MyThread t1 = new MyThread();
        t1.setName("Thread-A");

        Thread t2 = new Thread(new MyRunnable());
        t2.setName("Thread-B");

        t1.start();
        t2.start();
        // Output of both threads gets mixed -> concurrent execution
    }
}
