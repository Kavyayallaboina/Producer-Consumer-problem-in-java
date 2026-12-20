import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class ProducerConsumer {
    static BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(10);
    static AtomicInteger orderId = new AtomicInteger(1);
    static final int POISON = -1;

    static class Producer implements Runnable {
        public void run() {
            try {
                for (int i = 0; i < 100; i++) {
                    int order = orderId.getAndIncrement();
                    queue.put(order);
                    System.out.println("Produced: " + order);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    static class Consumer implements Runnable {
        public void run() {
            try {
                while (true) {
                    int order = queue.take();
                    if (order == POISON) break;
                    System.out.println("Consumed: " + order);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread[] consumers = new Thread[3];
        Thread[] producers = new Thread[2];

        for (int i = 0; i < 3; i++) {
            consumers[i] = new Thread(new Consumer());
            consumers[i].start();
        }

        for (int i = 0; i < 2; i++) {
            producers[i] = new Thread(new Producer());
            producers[i].start();
        }

        for (Thread p : producers) p.join();

        for (int i = 0; i < 3; i++)
            queue.put(POISON);

        for (Thread c : consumers) c.join();

        System.out.println("All 200 orders processed!");
    }
}