# Concurrency Prime Benchmark

This project benchmarks **prime number counting up to 100,000,000** using different threading strategies in Java.

## What It Does

- Counts primes from `1` to `100_000_000`
- Runs 4 modes:
  - Sequential
  - Static range split across 10 threads
  - Dynamic number-by-number scheduling with `AtomicInteger`
  - Dynamic chunk scheduling (batch size `1000`)
- Highlights fairer distribution of work to threads in dynamic scheduling modes
- Prints total execution time and total primes found for each mode

## Why This Project

It is a small, practical comparison of how workload distribution and thread fairness affect CPU-bound task performance.

## Main Files

- `src/main/java/PrimeBenchMarking.java` - benchmark runner and threading strategies
- `src/main/java/PrimeNumberChecker.java` - primality check logic

## Sample Performance Output

![Prime benchmark output](assets/prime-benchmark-performance.png)

The screenshot shows dynamic scheduling variants finishing much faster than the sequential run.
