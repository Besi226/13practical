import java.io.*;
import java.text.*;

public class timeMethods {

    public static int N = 10000;

    public static void main(String args[]) {

        DecimalFormat twoD  = new DecimalFormat("0.00");
        DecimalFormat fourD = new DecimalFormat("0.0000");
        DecimalFormat fiveD = new DecimalFormat("0.00000");

        // Set up sorted array and target
        int[] arr    = new int[N];
        for (int i = 0; i < N; i++) arr[i] = i;
        int target   = N / 2;

        long   start, finish;
        double runTime  = 0, runTime2 = 0, time;
        int    n           = N;
        int    repetition, repetitions = 30;

        // ── Linear Search Timing ─────────────────────────────────────────
        runTime  = 0;
        runTime2 = 0;

        for (repetition = 0; repetition < repetitions; repetition++) {
            start = System.nanoTime();

            linearsearch(arr, target, N);

            finish = System.nanoTime();

            time      = (double)(finish - start) / 1_000_000.0; // convert to ms
            runTime  += time;
            runTime2 += (time * time);
        }

        double aveRuntimeLinear   = runTime / repetitions;
        double stdDeviationLinear =
                Math.sqrt((runTime2 - repetitions * aveRuntimeLinear * aveRuntimeLinear)
                        / (repetitions - 1));

        System.out.printf("\n\fLinear Search Statistics\n");
        System.out.println("________________________________________________");
        System.out.println("Total time        = " + twoD.format(runTime / 1000)        + " s.");
        System.out.println("Total time\u00b2       = " + twoD.format(runTime2)               + " ms\u00b2");
        System.out.println("Average time      = " + fiveD.format(aveRuntimeLinear / 1000)
                + " s. \u00B1 "          + fourD.format(stdDeviationLinear)   + " ms.");
        System.out.println("Standard deviation= " + fourD.format(stdDeviationLinear)   + " ms.");
        System.out.println("n                 = " + n);
        System.out.println("Average time/elem = " + fiveD.format(aveRuntimeLinear / n * 1000)
                + " \u00B5s.");
        System.out.println("Repetitions       = " + repetitions);
        System.out.println("________________________________________________\n");

        // ── Binary Search Timing ─────────────────────────────────────────
        runTime  = 0;
        runTime2 = 0;

        for (repetition = 0; repetition < repetitions; repetition++) {
            start = System.nanoTime();

            binarysearch(arr, target, 0, N - 1);

            finish = System.nanoTime();

            time      = (double)(finish - start) / 1_000_000.0; // convert to ms
            runTime  += time;
            runTime2 += (time * time);
        }

        double aveRuntimeBinary   = runTime / repetitions;
        double stdDeviationBinary =
                Math.sqrt((runTime2 - repetitions * aveRuntimeBinary * aveRuntimeBinary)
                        / (repetitions - 1));

        System.out.printf("\fBinary Search Statistics\n");
        System.out.println("________________________________________________");
        System.out.println("Total time        = " + twoD.format(runTime / 1000)        + " s.");
        System.out.println("Total time\u00b2       = " + twoD.format(runTime2)               + " ms\u00b2");
        System.out.println("Average time      = " + fiveD.format(aveRuntimeBinary / 1000)
                + " s. \u00B1 "          + fourD.format(stdDeviationBinary)   + " ms.");
        System.out.println("Standard deviation= " + fourD.format(stdDeviationBinary)   + " ms.");
        System.out.println("n                 = " + n);
        System.out.println("Average time/elem = " + fiveD.format(aveRuntimeBinary / n * 1000)
                + " \u00B5s.");
        System.out.println("Repetitions       = " + repetitions);
        System.out.println("________________________________________________\n");
    }

    // ── Linear Search ────────────────────────────────────────────────────
    static int linearsearch(int[] arr, int target, int n) {
        for (int i = 0; i < n; i++) {
            if (arr[i] == target) return i;
        }
        return -1;
    }

    // ── Binary Search ────────────────────────────────────────────────────
    static int binarysearch(int[] arr, int target, int low, int high) {
        while (low <= high) {
            int mid = (low + high) / 2;
            if      (arr[mid] == target) return mid;
            else if (arr[mid] <  target) low  = mid + 1;
            else                         high = mid - 1;
        }
        return -1;
    }

}