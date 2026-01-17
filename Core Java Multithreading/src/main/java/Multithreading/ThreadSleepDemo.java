package main.java.Multithreading;

class SleepDemo extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Count: " + i + " by " + Thread.currentThread().getName());
            try {
                Thread.sleep(500); // pause for 0.5 second
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
public class ThreadSleepDemo {
    public static void main(String[] args) {
        SleepDemo t1 = new SleepDemo();
        t1.start();
    }
}
