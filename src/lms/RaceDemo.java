package lms;

public class RaceDemo {
    private static volatile int counter;

    private static void incrementUnsync() {
        counter++;
    }

    private static synchronized void incrementSync() {
        counter++;
    }

    private static int run(boolean sync) throws InterruptedException {
        counter = 0;
        Runnable task = () -> {
            for (int i = 0; i < 1_000_000; i++) {
                if (sync) incrementSync();
                else incrementUnsync();
            }
        };
        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        return counter;
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Expected      : 2000000");
        System.out.println("Unsynchronized: " + run(false));
        System.out.println("Synchronized  : " + run(true));
    }
}