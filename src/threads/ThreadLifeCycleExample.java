package threads;

class LifeCycleThread implements Runnable {
    public void run() {
        System.out.println("Thread started running: " + Thread.currentThread().getState());
        
        try {
            Thread.sleep(2000);  // Thread enters Timed Waiting state
            System.out.println("Thread is in Timed Waiting state: " + Thread.currentThread().getState());
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        synchronized (this) {
            try {
                wait(1000);  // Thread enters Waiting state
                System.out.println("Thread is in Waiting state: " + Thread.currentThread().getState());
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Thread finishing: " + Thread.currentThread().getState());  // Thread moves to Terminated
    }
}

public class ThreadLifeCycleExample {
    public static void main(String[] args) throws InterruptedException {
        LifeCycleThread lifeCycle = new LifeCycleThread();
        Thread thread = new Thread(lifeCycle);
        
        // New state
        System.out.println("Thread state after creation (New): " + thread.getState());
        
        thread.start();
        
        // Runnable state
        System.out.println("Thread state after start() (Runnable): " + thread.getState());
        
        // Allow time for the thread to move into Timed Waiting
        Thread.sleep(500);
        System.out.println("Thread state after sleep (Timed Waiting): " + thread.getState());
        
        // Allow time for the thread to enter Waiting state
        Thread.sleep(3000);
        System.out.println("Thread state after wait() (Waiting): " + thread.getState());

        thread.join();  // Wait for thread to finish
        
        // Terminated state
        System.out.println("Thread state after completion (Terminated): " + thread.getState());
    }
}
