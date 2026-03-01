package streams;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.stream.Stream;

public class InfiniteStreamDemo {
	public static void main(String[] args) {
        // BlockingQueue to hold the infinite data
        BlockingQueue<Integer> queue = new LinkedBlockingQueue<>();

        // Executor service to run the data generation in a separate thread
        ExecutorService executor = Executors.newSingleThreadExecutor();

        // Infinite data generation using a separate thread
        executor.submit(() -> {
            int counter = 1;
            while (true) {
                try {
                    queue.put(counter++);  // Add data to the queue
                    Thread.sleep(500);    // Slow down the data generation for demonstration
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        });

        // Process the infinite data with streams
        new Thread(() -> {
            Stream.generate(() -> {
                try {
                    return queue.take(); // Take data from the queue (blocking call)
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return null;
                }
            })
            .filter(n -> n % 2 == 0)   // Only process even numbers
            .map(n -> n * 2)           // Map: Double each number
            .forEach(n -> System.out.println("Processed: " + n)); // Print results
        }).start();
    }
}
