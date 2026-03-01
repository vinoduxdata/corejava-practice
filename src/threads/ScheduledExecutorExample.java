package threads;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduledExecutorExample {
    public static void main(String[] args) {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);

        Runnable task = () -> System.out.println("Running task: " + System.currentTimeMillis());

        // Schedule to run after 2 seconds delay
        scheduler.schedule(task, 2, TimeUnit.SECONDS);

        // Schedule to run periodically every 3 seconds
        scheduler.scheduleAtFixedRate(task, 1, 3, TimeUnit.SECONDS);

        // Stop scheduler after 10 seconds
        scheduler.schedule(() -> scheduler.shutdown(), 10, TimeUnit.SECONDS);
    }
}

