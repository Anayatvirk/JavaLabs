package lab09;

import java.util.concurrent.*;

class FactorialTask implements Callable<Integer> {
    int n;
    FactorialTask(int n) { this.n = n; }

    public Integer call() {
        int f = 1;
        for (int i = 1; i <= n; i++) f = f * i;
        return f;
    }
}

class SquareTask implements Callable<Integer> {
    int n;
    SquareTask(int n) { this.n = n; }

    public Integer call() {
        return n * n;
    }
}

class SumTask implements Callable<Integer> {
    int n;
    SumTask(int n) { this.n = n; }

    public Integer call() {
        int sum = 0;
        for (int i = 1; i <= n; i++) sum = sum + i;
        return sum;
    }
}

public class Lab09_CallableFuture {
    public static void main(String[] args) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        Future<Integer> f1 = executor.submit(new FactorialTask(5));
        Future<Integer> f2 = executor.submit(new SquareTask(12));
        Future<Integer> f3 = executor.submit(new SumTask(100));

        System.out.println("Factorial of 5   = " + f1.get());   // get() waits for result
        System.out.println("Square of 12     = " + f2.get());
        System.out.println("Sum of 1 to 100  = " + f3.get());

        executor.shutdown();

        // ---- ScheduledExecutorService ----
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        System.out.println("Scheduling a task to run after 2 seconds...");

        scheduler.schedule(() -> {
            System.out.println("Scheduled task executed after delay!");
        }, 2, TimeUnit.SECONDS);

        scheduler.shutdown();
        scheduler.awaitTermination(5, TimeUnit.SECONDS);
        System.out.println("Main finished");
    }
}
