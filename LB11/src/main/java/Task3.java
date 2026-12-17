import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Task3 {
    public static void run() {
        int N = 100_000;
        int S = 5;
        int poolSize = 5;

        try (ExecutorService executor = Executors.newFixedThreadPool(poolSize)) {
            List<Future<Integer>> futures = new ArrayList<>();
            int segmentSize = N / S;

            for (int i = 0; i < S; i++) {
                int start = i * segmentSize + 1;
                int end = (i == S - 1) ? N : (i + 1) * segmentSize;
                futures.add(executor.submit(new PrimeCounter(start, end)));
            }

            int totalPrimes = 0;
            for (Future<Integer> f : futures) {
                totalPrimes += f.get();
            }

            System.out.println("Многопоточный результат: " + totalPrimes + " простых чисел.");

            int singleThreadResult = 0;
            for (int i = 1; i <= N; i++) {
                if (isPrime(i)) singleThreadResult++;
            }
            System.out.println("Однопоточный эталон: " + singleThreadResult + " простых чисел.");
            System.out.println("Совпадает: " + (totalPrimes == singleThreadResult));

        } catch (Exception e) {
            System.err.println("Ошибка при выполнении расчета: " + e.getMessage());
        }
    }

    static boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n <= 3) return true;
        if (n % 2 == 0 || n % 3 == 0) return false;
        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) return false;
        }
        return true;
    }

    static class PrimeCounter implements java.util.concurrent.Callable<Integer> {
        private final int start;
        private final int end;

        PrimeCounter(int start, int end) {
            this.start = start;
            this.end = end;
        }

        @Override
        public Integer call() {
            int count = 0;
            for (int i = start; i <= end; i++) {
                if (isPrime(i)) count++;
            }
            return count;
        }
    }
}