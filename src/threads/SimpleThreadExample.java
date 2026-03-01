package threads;

//Basic thread creation by extending Thread class
class MyThread extends Thread {
 public void run() {
     System.out.println("Thread is running: " + Thread.currentThread().getName());
 }
}

public class SimpleThreadExample {
 public static void main(String[] args) {
     MyThread t1 = new MyThread();
     MyThread t2 = new MyThread();
     t1.start();  // Start thread t1
     t2.start();  // Start thread t2
 }
}

