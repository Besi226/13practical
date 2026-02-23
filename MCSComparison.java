// Code is stored as timeMethods.java
import java.io.*;
import java.text.*;
import java.util.Random;

public class timeMethods {

    public static int N = 32654; // total number of records in ulysses.numbered

    // ── Node record: holds integer key + associated text data ─────────────
    static class Node {
        int    key;
        String data;
        Node(int key, String data) {
            this.key  = key;
            this.data = data;
        }
    }

    // ── Global array of records ───────────────────────────────────────────
    static Node[] records = new Node[N];

    // =====================================================================
    public static void main(String[] args) throws IOException {

        DecimalFormat twoD  = new DecimalFormat("0.00");
        DecimalFormat fourD = new DecimalFormat("0.0000");
        DecimalFormat fiveD = new DecimalFormat("0.00000");

        // ── 1. Load ulysses.numbered into the records array ───────────────
        BufferedReader br = new BufferedReader(new FileReader("ulysses.numbered"));
        String line;
        int idx = 0;
        while ((line = br.readLine()) != null && idx < N) {
            // Each line: "00001 some text..."
            // Key is the first token (1–5 digits), rest is the data string.
            int spacePos = line.indexOf(' ');
            int key;
            String data;
            if (spacePos >= 0) {
                key  = Integer.parseInt(line.substring(0, spacePos).trim());
                data = line.substring(spacePos + 1);
            } else {
                key  = Integer.parseInt(line.trim());
                data = "";
            }
            records[idx++] = new Node(key, data);
        }
        br.close();
        int n = idx; // actual number of records loaded (should equal N = 32654)

        // Array is already sorted by key (keys 00001–32654 in order),
        // so binary search can be applied directly.

        // ── 2. Generate 30 random keys in range [1, 32654] ───────────────
        Random rng         = new Random(42); // fixed seed for reproducibility
        int repetitions    = 30;
        int[] searchKeys   = new int[repetitions];
        for (int i = 0; i < repetitions; i++) {
            searchKeys[i] = rng.nextInt(32654) + 1; // 1 to 32654 inclusive
        }

        long   start, finish;
        double runTime, runTime2, time;

        // =====================================================================
        // ── 3. Time LINEAR SEARCH ─────────────────────────────────────────
        // =====================================================================
        runTime  = 0;
        runTime2 = 0;

        for (int repetition = 0; repetition < repetitions; repetition++) {
            start = System.nanoTime();

            linearsearch(records, searchKeys[repetition], n);

            finish = System.nanoTime();

            time      = (double)(finish - start) / 1_000_000.0; // nanoseconds → ms
            runTime  += time;
            runTime2 += (time * time);
        }

        double aveRuntimeLinear   = runTime / repetitions;
        double stdDeviationLinear =
                Math.sqrt((runTime2 - repetitions * aveRuntimeLinear * aveRuntimeLinear)
                        / (repetitions - 1));

        System.out.printf("\n\fLinear Search Statistics\n");
        System.out.println("________________________________________________");
        System.out.println("Total time        =  " + twoD.format(runTime / 1000)              + " s.");
        System.out.println("Total time\u00b2       =  " + twoD.format(runTime2)                    + " ms\u00b2");
        System.out.println("Average time      =  " + fiveD.format(aveRuntimeLinear / 1000)
                + " s. \u00B1 "           + fourD.format(stdDeviationLinear)          + " ms.");
        System.out.println("Standard deviation=  " + fourD.format(stdDeviationLinear)          + " ms.");
        System.out.println("n                 =  " + n);
        System.out.println("Average time/run  =  " + fiveD.format(aveRuntimeLinear / n * 1000) + " \u00B5s.");
        System.out.println("Repetitions       =  " + repetitions);
        System.out.println("________________________________________________\n");

        // =====================================================================
        // ── 4. Time BINARY SEARCH ─────────────────────────────────────────
        // =====================================================================
        runTime  = 0;
        runTime2 = 0;

        for (int repetition = 0; repetition < repetitions; repetition++) {
            start = System.nanoTime();

            binarysearch(records, searchKeys[repetition], 0, n - 1);

            finish = System.nanoTime();

            time      = (double)(finish - start) / 1_000_000.0; // nanoseconds → ms
            runTime  += time;
            runTime2 += (time * time);
        }

        double aveRuntimeBinary   = runTime / repetitions;
        double stdDeviationBinary =
                Math.sqrt((runTime2 - repetitions * aveRuntimeBinary * aveRuntimeBinary)
                        / (repetitions - 1));

        System.out.printf("\fBinary Search Statistics\n");
        System.out.println("________________________________________________");
        System.out.println("Total time        =  " + twoD.format(runTime / 1000)              + " s.");
        System.out.println("Total time\u00b2       =  " + twoD.format(runTime2)                    + " ms\u00b2");
        System.out.println("Average time      =  " + fiveD.format(aveRuntimeBinary / 1000)
                + " s. \u00B1 "           + fourD.format(stdDeviationBinary)          + " ms.");
        System.out.println("Standard deviation=  " + fourD.format(stdDeviationBinary)          + " ms.");
        System.out.println("n                 =  " + n);
        System.out.println("Average time/run  =  " + fiveD.format(aveRuntimeBinary / n * 1000) + " \u00B5s.");
        System.out.println("Repetitions       =  " + repetitions);
        System.out.println("________________________________________________\n");

        // ── 5. Final four-number summary ──────────────────────────────────
        System.out.println("=== Final Result (4 numbers) ===");
        System.out.println("Linear  avg = " + fiveD.format(aveRuntimeLinear)   + " ms"
                + "   std dev = " + fourD.format(stdDeviationLinear)  + " ms");
        System.out.println("Binary  avg = " + fiveD.format(aveRuntimeBinary)   + " ms"
                + "   std dev = " + fourD.format(stdDeviationBinary)  + " ms");
    }

    // =====================================================================
    // ── Linear Search: scans from index 0 to n-1 ─────────────────────────
    // Returns index of matching Node, or -1 if not found.
    // =====================================================================
    static int linearsearch(Node[] arr, int target, int n) {
        for (int i = 0; i < n; i++) {
            if (arr[i].key == target) return i;
        }
        return -1;
    }

    // =====================================================================
    // ── Binary Search: requires arr to be sorted by key ──────────────────
    // Returns index of matching Node, or -1 if not found.
    // =====================================================================
    static int binarysearch(Node[] arr, int target, int low, int high) {
        while (low <= high) {
            int mid = (low + high) / 2;
            if      (arr[mid].key == target) return mid;
            else if (arr[mid].key <  target) low  = mid + 1;
            else                             high = mid - 1;
        }
        return -1;
    }
}