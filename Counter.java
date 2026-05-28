public class Counter {

    private static int c = 0;

    public static synchronized void increment() {
        c++;
    }

    public static synchronized void decrement() {
        c--;
    }

    public static int value() {
        return c;
    }

    public static void main (String[] args) {
        Thread thread1 = new Thread(() -> {
            increment();
        }, "Thread 1");

        Thread thread2 = new Thread(() -> {
            decrement();
        }, "Thread 2");

        thread1.start();
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println(value());
    }
}