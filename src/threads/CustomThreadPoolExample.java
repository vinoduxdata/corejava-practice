package threads;

import java.util.concurrent.*;

public class CustomThreadPoolExample {
    public static void main(String[] args) {
        ThreadPoolExecutor executor = new ThreadPoolExecutor(
            2, 5, 60, TimeUnit.SECONDS, new LinkedBlockingQueue<Runnable>()
        );

        for (int i = 0; i < 10; i++) {
            executor.execute(() -> {
                System.out.println("Thread running: " + Thread.currentThread().getName());
            });
        }

        executor.shutdown();
    }
}
