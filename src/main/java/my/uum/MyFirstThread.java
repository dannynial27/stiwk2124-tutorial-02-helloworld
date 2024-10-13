package Tutorial2;

public class MyFirstThread extends Thread {

    public MyFirstThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        System.out.println("Hello Thread " + Thread.currentThread().getName());
    }

    public static void main(String[] args) {
        // Display the current thread information
        System.out.println("Main Thread Name: " + Thread.currentThread().getName());
        System.out.println("Main Thread ID: " + Thread.currentThread().getId());

        // Create the first two threads
        MyFirstThread helloThread1 = new MyFirstThread("Thread-1");
        MyFirstThread helloThread2 = new MyFirstThread("Thread-2");

        // Create the third thread and set its name to 'Malaysia'
        MyFirstThread helloThread3 = new MyFirstThread("Malaysia");

        // Start all threads
        helloThread1.start();
        helloThread2.start();
        helloThread3.start();
    }
}
