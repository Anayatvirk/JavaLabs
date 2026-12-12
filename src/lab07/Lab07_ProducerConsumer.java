package lab07;

import java.util.LinkedList;

class Buffer {
    LinkedList<Integer> list = new LinkedList<>();
    int capacity = 3;

    synchronized void produce(int item) throws InterruptedException {
        while (list.size() == capacity) {
            System.out.println("Buffer FULL. Producer waiting...");
            wait();
        }
        list.add(item);
        System.out.println("Produced: " + item + "  | Buffer: " + list);
        notifyAll();
    }

    synchronized int consume() throws InterruptedException {
        while (list.isEmpty()) {
            System.out.println("Buffer EMPTY. Consumer waiting...");
            wait();
        }
        int item = list.removeFirst();
        System.out.println("Consumed: " + item + "  | Buffer: " + list);
        notifyAll();
        return item;
    }
}

class Producer extends Thread {
    Buffer buffer;
    Producer(Buffer b) { buffer = b; }

    public void run() {
        try {
            for (int i = 1; i <= 8; i++) {
                buffer.produce(i);
                Thread.sleep(100);
            }
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

class Consumer extends Thread {
    Buffer buffer;
    Consumer(Buffer b) { buffer = b; }

    public void run() {
        try {
            for (int i = 1; i <= 8; i++) {
                buffer.consume();
                Thread.sleep(400); // slower, so buffer becomes full
            }
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

public class Lab07_ProducerConsumer {
    public static void main(String[] args) {
        Buffer b = new Buffer();
        new Producer(b).start();
        new Consumer(b).start();
    }
}
