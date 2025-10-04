package cli;

import algorithms.Majority;
import algorithms.Majority.Metrics;
import algorithms.Majority.Result;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;


public class Runner {

    private static final Random rng = new Random(42);

    public static int[] randomArray(int n, int maxValue) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = rng.nextInt(maxValue);
        return a;
    }

    public static int[] majorityArray(int n, int value) {
        int[] a = new int[n];
        int need = n / 2 + 1;
        for (int i = 0; i < need; i++) a[i] = value;
        for (int i = need; i < n; i++) a[i] = rng.nextInt(Math.max(2, n));
        // Shuffle
        for (int i = 0; i < n; i++) {
            int j = rng.nextInt(n);
            int tmp = a[i]; a[i] = a[j]; a[j] = tmp;
        }
        return a;
    }

    public static int[] nearlySortedArray(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = i;
        int swaps = Math.max(1, n / 100);
        for (int s = 0; s < swaps; s++) {
            int i = rng.nextInt(n);
            int j = rng.nextInt(n);
            int tmp = a[i]; a[i] = a[j]; a[j] = tmp;
        }
        return a;
    }

    public static void main(String[] args) throws IOException {
        int[] sizes = {100, 1000, 10000, 100000};
        String[] types = {"random", "majority", "nearly_sorted"};

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("boyer_moore_bench.csv"))) {
            bw.write("n,type,trial,timeNs,isMajority,candidate,count\n");
            for (int n : sizes) {
                for (String type : types) {
                    for (int trial = 1; trial <= 3; trial++) {
                        int[] arr;
                        if (type.equals("random")) arr = randomArray(n, 100);
                        else if (type.equals("majority")) arr = majorityArray(n, 42);
                        else arr = nearlySortedArray(n);

                        Metrics m = new Metrics();
                        long t0 = System.nanoTime();
                        Result r = Majority.findMajority(arr, m);
                        long t1 = System.nanoTime();
                        m.timeNs = t1 - t0;

                        bw.write(String.format(Locale.ROOT,
                                "%d,%s,%d,%d,%b,%s,%d\n",
                                n, type, trial, m.timeNs, r.isMajority, r.candidate, r.count));
                    }
                }
            }
        }
        System.out.println("Benchmark results saved to boyer_moore_bench.csv");
    }
}
