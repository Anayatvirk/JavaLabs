package lab08;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

class PrintTask implements Runnable {
    int taskNo;

    PrintTask(int taskNo) {
        this.taskNo = taskNo;
    }

    public void run() {
        System.out.println("Task " + taskNo + " is running on " + Thread.currentThread().getName());
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            System.out.println(e);
        }
        System.out.println("Task " + taskNo + " completed");
    }
}

public class Lab08_ThreadPool {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(3); // 3 threads

        for (int i = 1; i <= 6; i++) {
            executor.submit(new PrintTask(i));   // 6 tasks, only 3 threads
        }

        executor.shutdown();  // no new tasks accepted
        boolean done = executor.awaitTermination(10, TimeUnit.SECONDS);
        System.out.println("All tasks finished? " + done);
    }
}
