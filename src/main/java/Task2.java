import java.util.concurrent.atomic.AtomicInteger;

public class Task2 {
    public static void run() throws InterruptedException {
        int T = 2;
        int I = 100_000;
        int startValue = 200_000;

        Counter unsafeCounter = new Counter(startValue);
        Thread[] unsafeThreads = new Thread[T];
        for (int i = 0; i < T; i++) {
            unsafeThreads[i] = new Thread(() -> {
                for (int j = 0; j < I; j++) unsafeCounter.decrementUnsafe();
            });
            unsafeThreads[i].start();
        }
        for (Thread t : unsafeThreads) t.join();
        System.out.println("Unsafe stock: " + unsafeCounter.getValue() + " (ожидалось 0)");

        Counter syncCounter = new Counter(startValue);
        Thread[] syncThreads = new Thread[T];
        for (int i = 0; i < T; i++) {
            syncThreads[i] = new Thread(() -> {
                for (int j = 0; j < I; j++) syncCounter.decrementSync();
            });
            syncThreads[i].start();
        }
        for (Thread t : syncThreads) t.join();
        System.out.println("Synchronized stock: " + syncCounter.getValue() + " (ожидалось 0)");

        AtomicInteger atomicStock = new AtomicInteger(startValue);
        Thread[] atomicThreads = new Thread[T];
        for (int i = 0; i < T; i++) {
            atomicThreads[i] = new Thread(() -> {
                for (int j = 0; j < I; j++) atomicStock.decrementAndGet();
            });
            atomicThreads[i].start();
        }
        for (Thread t : atomicThreads) t.join();
        System.out.println("Atomic stock: " + atomicStock.get() + " (ожидалось 0)");
    }

    static class Counter {
        private int value;
        Counter(int value) { this.value = value; }
        int getValue() { return value; }
        void decrementUnsafe() { value--; }
        synchronized void decrementSync() { value--; }
    }
}