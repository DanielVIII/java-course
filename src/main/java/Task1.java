import java.util.ArrayList;
import java.util.List;

public class Task1 {
    public static void run() throws InterruptedException {
        int K = 4;
        int M = 7;
        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < K; i++) {
            final int threadId = i;
            Thread t = new Thread(() -> {
                for (int j = 1; j <= M; j++) {
                    System.out.println("warehouse#printer-" + threadId + "#" + j);
                }
            });
            threads.add(t);
            t.start();
        }
        for (Thread t : threads) {
            t.join();
        }
    }
}