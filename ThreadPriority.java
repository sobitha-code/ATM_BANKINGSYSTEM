ThreadPriority:
public class ThreadPriority implements Runnable {

    public void run() {
System.out.println("running thread name is: " + Thread.currentThread().getName());
System.out.println("running thread priority is: " + Thread.currentThread().getPriority());
    }

    public static void main(String args[]) {
ThreadPriority task1 = new ThreadPriority();
ThreadPriority task2 = new ThreadPriority();

        // Wrap the Runnable objects inside Thread objects
        Thread t1 = new Thread(task1, "LowPriorityThread");
        Thread t2 = new Thread(task2, "HighPriorityThread");

        // Set priorities on the Thread objects
        t1.setPriority(Thread.MIN_PRIORITY); // Priority 1
        t1.start();
        t2.setPriority(Thread.MAX_PRIORITY); // Priority 10

        // Start the threads

        t2.start();
    }

}