import java.util.concurrent.atomic.AtomicInteger;

public class PrimeBenchMarking {
    private static final int LIMIT = 100_000_000;
    private static final int THREAD_COUNT = 10;

    public static void main(String[] args) throws InterruptedException {
        sequentialCheck();
        parallelCheck();
        dynamicParallelPrimeCheck();
        dynamicParallelPrimeCheckWithChunk();
    }

    private static void sequentialCheck() {
        System.out.println("Starting sequential check....");
        long start = System.currentTimeMillis();
        int countSeq = 0;
        for (int i = 1; i <= LIMIT; i++) {
            if (PrimeNumberChecker.isPrime(i)) {
                countSeq += 1;
            }
        }
        long end = System.currentTimeMillis();
        System.out.println("Sequential Time: " + (end - start) + " ms. Primes found: " + countSeq);
    }

    private static void parallelCheck() throws InterruptedException {

        Long startTime = System.currentTimeMillis();
        final AtomicInteger totalPrimes = new AtomicInteger();

        int batchSize = LIMIT / THREAD_COUNT;
        Thread[] threads = new Thread[THREAD_COUNT];

        System.out.println("Starting threads");
        long progrmStart = System.currentTimeMillis();

        for (int i = 0; i < THREAD_COUNT; i++) {
            final int threadId = i + 1;
            final int start = (i * batchSize) + 1;
            final int end = (threadId == THREAD_COUNT ? LIMIT : (i + 1) * batchSize);

            threads[i] = new Thread(() -> {
                long threadStartTime = System.currentTimeMillis();
                int localCount = 0;
                for (int j = start; j <= end; j++) {
                    if (PrimeNumberChecker.isPrime(j)) {
                        localCount += 1;
                    }
                }
                totalPrimes.addAndGet(localCount);
                long ThreadEndTime = System.currentTimeMillis();
                System.out.println("Thread " + threadId + " finished in " + (ThreadEndTime - threadStartTime) + " ms" + "range: " + start + ":" + end);
            });
            threads[i].start();
        }

        for (Thread t : threads) {
            t.join();
        }

        long endTime = System.currentTimeMillis();
        System.out.println("Total execution time: " + (endTime - startTime));
        System.out.println("Total primes found: " + totalPrimes.get());


    }

    private static void dynamicParallelPrimeCheck() throws InterruptedException {
        Thread[] threads = new Thread[THREAD_COUNT];
        final AtomicInteger nextNumber = new AtomicInteger(1);
        final AtomicInteger totalPrimes = new AtomicInteger(0);
        long startTime = System.currentTimeMillis();

        for (int i = 0; i < THREAD_COUNT; i++) {
            int threadId = i + 1;
            threads[i] = new Thread(() -> {
                long threadStartTime = System.currentTimeMillis();
                int num;
                int localCount = 0;
                while ((num = nextNumber.getAndIncrement()) <= LIMIT) {
                    if (PrimeNumberChecker.isPrime(num)) {
                        localCount += 1;
                    }
                }
                totalPrimes.addAndGet(localCount);
                long threadEndTime = System.currentTimeMillis();
                System.out.println("Thread " + threadId + " finished in " + (threadEndTime - threadStartTime) + " ms");
            });
            threads[i].start();
        }

        for (Thread t : threads) {
            t.join();
        }

        long endTime = System.currentTimeMillis();

        System.out.println("Total execution time: " + (endTime - startTime) + " ms");
        System.out.println("Total primes found: " + totalPrimes.get());
}

    private static void dynamicParallelPrimeCheckWithChunk() throws InterruptedException {

        final int batchSize = 1000;
        Thread[] threads = new Thread[THREAD_COUNT];
        final AtomicInteger nextNumber = new AtomicInteger(1);
        final AtomicInteger totalPrimes = new AtomicInteger(0);
        long startTime = System.currentTimeMillis();

        for (int i = 0; i < THREAD_COUNT; i++) {
            int threadId = i + 1;
            threads[i] = new Thread(() -> {
                long threadStartTime = System.currentTimeMillis();
                int num;
                int localCount = 0;
                int start = 0;

                while (true) {
                    int batchStart = nextNumber.getAndAdd(batchSize);
                    if (batchStart > LIMIT) {
                        break;
                    }
                    int batchEnd = Math.min(batchStart + batchSize-1, LIMIT);
                    for (int k = batchStart; k <= batchEnd; k++) {
                        if (PrimeNumberChecker.isPrime(k)) {
                            localCount += 1;
                        }
                    }
                }

                totalPrimes.addAndGet(localCount);
                long threadEndTime = System.currentTimeMillis();
                System.out.println("Thread " + threadId + " finished in " + (threadEndTime - threadStartTime) + " ms");
            });
            threads[i].start();
        }

        for (Thread t : threads) {
            t.join();
        }

        long endTime = System.currentTimeMillis();

        System.out.println("Total execution time: " + (endTime - startTime) + " ms");
        System.out.println("Total primes found: " + totalPrimes.get());
    }
}
