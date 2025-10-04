package algorithms;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Objects;

public class Majority {

    public static class Metrics {
        public long comparisons = 0;
        public long assignments = 0;
        public long arrayAccesses = 0;
        public long timeNs = 0;

        public void reset() {
            comparisons = assignments = arrayAccesses = timeNs = 0;
        }

        @Override
        public String toString() {
            return String.format("comparisons=%d, assignments=%d, arrayAccesses=%d, timeNs=%d",
                    comparisons, assignments, arrayAccesses, timeNs);
        }
    }


    public static class Result {
        public final Integer candidate;
        public final boolean isMajority;
        public final int count;
        public final int firstIndex;

        public Result(Integer candidate, boolean isMajority, int count, int firstIndex) {
            this.candidate = candidate;
            this.isMajority = isMajority;
            this.count = count;
            this.firstIndex = firstIndex;
        }

        @Override
        public String toString() {
            return String.format("candidate=%s, isMajority=%b, count=%d, firstIndex=%d",
                    candidate == null ? "null" : candidate.toString(), isMajority, count, firstIndex);
        }
    }

    public static Result findMajority(int[] arr, Metrics metrics) {
        Objects.requireNonNull(arr, "Input array cannot be null");
        if (metrics != null) metrics.reset();
        if (arr.length == 0) return new Result(null, false, 0, -1);

        Integer candidate = null;
        int count = 0;

        for (int value : arr) {
            if (metrics != null) metrics.arrayAccesses++;
            if (count == 0) {
                candidate = value;
                count = 1;
                if (metrics != null) metrics.assignments += 2;
            } else {
                if (metrics != null) metrics.comparisons++;
                if (candidate.equals(value)) {
                    count++;
                } else {
                    count--;
                }
                if (metrics != null) metrics.assignments++;
            }
        }

        // Verify the candidate
        int occurrences = 0;
        int firstIndex = -1;
        for (int i = 0; i < arr.length; i++) {
            if (metrics != null) metrics.arrayAccesses++;
            if (candidate != null && arr[i] == candidate) {
                occurrences++;
                if (firstIndex == -1) firstIndex = i;
            }
        }
        boolean isMajority = occurrences > arr.length / 2;
        return new Result(candidate, isMajority, occurrences, firstIndex);
    }

    public static void main(String[] args) throws IOException {
        int[] example = {1, 2, 1, 1, 3, 1, 1};
        Metrics m = new Metrics();

        long t0 = System.nanoTime();
        Result r = findMajority(example, m);
        long t1 = System.nanoTime();
        m.timeNs = t1 - t0;

        System.out.println("Result: " + r);
        System.out.println("Metrics: " + m);

        // Write metrics to CSV
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("boyer_moore_example.csv"))) {
            bw.write("n,isMajority,candidate,count,firstIndex,comparisons,assignments,arrayAccesses,timeNs\n");
            bw.write(String.format("%d,%b,%s,%d,%d,%d,%d,%d,%d\n",
                    example.length, r.isMajority, r.candidate, r.count, r.firstIndex,
                    m.comparisons, m.assignments, m.arrayAccesses, m.timeNs));
        }
    }
}
