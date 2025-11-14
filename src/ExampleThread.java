//1. Extending the Thread Class
//
class MyThread extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() + " - Count: " + i);
            try {
                Thread.sleep(500); // Sleep for 500ms
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}
/*1.A thread is a lightweight subprocess, the smallest unit of processing.
2.Java provides built-in support for multithreaded programming, allowing you to execute multiple tasks concurrently.

Key Concepts
Multithreading: Running multiple threads simultaneously
Main Thread: Every Java program has at least one thread (the main thread)
Concurrency: Multiple threads can share CPU time, appearing to run simultaneously
* */

