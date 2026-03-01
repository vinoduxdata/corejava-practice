package threads;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockExample {
    private Lock lock = new ReentrantLock();
    private Condition condition = lock.newCondition();

    public void task1() {
        lock.lock();
        try {
            System.out.println("Task1 started");
            condition.await();  // Wait for signal
            System.out.println("Task1 resumed");
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            lock.unlock();
        }
    }

    public void task2() {
        lock.lock();
        try {
            System.out.println("Task2 started, signaling task1");
            condition.signal();  // Signal task1 to continue
        } finally {
            lock.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        ReentrantLockExample example = new ReentrantLockExample();

        Thread t1 = new Thread(example::task1);
        Thread t2 = new Thread(example::task2);

        t1.start();
        Thread.sleep(1000);
        t2.start();
    }
}
