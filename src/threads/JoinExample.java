package threads;

public class JoinExample {
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(() -> {
            System.out.println("Thread 1 started");
            try { Thread.sleep(2000); } catch (InterruptedException e) {}
            System.out.println("Thread 1 completed");
        });

        Thread t2 = new Thread(() -> System.out.println("Thread 2 running"));

        t1.start();
        t1.join();  // Main thread waits for t1 to finish
        t2.start();
    }
}
