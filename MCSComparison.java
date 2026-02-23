// 4484612
// Besi Indiphile
// CSC 211

import java.util.Random;

public class MCSComparison {

    // ---------------- O(n^3) ----------------
    public static long mcsOn3(int[] X) {
        int n = X.length;
        long count = 0;
        int maxsofar = 0;

        for (int low = 0; low < n; low++) {
            for (int high = low; high < n; high++) {
                int sum = 0;
                for (int r = low; r < high; r++) {
                    sum += X[r];
                    count++;   // CORE OPERATION
                    if (sum > maxsofar) {
                        maxsofar = sum;
                    }
                }
            }
        }
        return count;
    }

    // ---------------- O(n^2) A ----------------
    public static long mcsOn2A(int[] X) {
        int n = X.length;
        long count = 0;
        int maxsofar = 0;

        for (int low = 0; low < n; low++) {
            int sum = 0;
            for (int r = low; r < n; r++) {
                sum += X[r];
                count++;   // CORE OPERATION
                if (sum > maxsofar) {
                    maxsofar = sum;
                }
            }
        }
        return count;
    }

    // ---------------- O(n^2) B ----------------
    public static long mcsOn2B(int[] X) {
        int n = X.length;
        long count = 0;

        int[] sumTo = new int[n + 1];
        sumTo[0] = 0;

        for (int i = 0; i < n; i++) {
            sumTo[i + 1] = sumTo[i] + X[i];
        }

        int maxsofar = 0;

        for (int low = 0; low < n; low++) {
            for (int high = low; high < n; high++) {
                int sum = sumTo[high + 1] - sumTo[low];
                count++;  // CORE OPERATION
                if (sum > maxsofar) {
                    maxsofar = sum;
                }
            }
        }
        return count;
    }

    // ---------------- O(n) ----------------
    public static long mcsOn(int[] X) {
        int n = X.length;
        long count = 0;

        int maxSoFar = 0;
        int maxToHere = 0;

        for (int i = 0; i < n; i++) {
            maxToHere = Math.max(maxToHere + X[i], 0);
            maxSoFar = Math.max(maxSoFar, maxToHere);
            count++;  // CORE OPERATION
        }

        return count;
    }

    // ---------------- ARRAY GENERATOR ----------------
    public static int[] generateArray(int n) {
        Random rand = new Random();
        int[] X = new int[n];

        for (int i = 0; i < n; i++) {
            int value = rand.nextInt(n) + 1;
            if (rand.nextBoolean()) {
                value = -value;
            }
            X[i] = value;
        }

        return X;
    }

    // ---------------- MAIN ----------------
    public static void main(String[] args) {

        int[] sizes = {100, 1000, 10000, 100000, 1000000};

        System.out.printf("%-10s %-15s %-15s %-15s %-15s\n",
                "n", "O(n^3)", "O(n^2)A", "O(n^2)B", "O(n)");

        for (int n : sizes) {

            int[] X = generateArray(n);

            long c3 = (n <= 10000) ? mcsOn3(X) : 0; // avoid freezing
            long c2A = mcsOn2A(X);
            long c2B = mcsOn2B(X);
            long c1 = mcsOn(X);

            System.out.printf("%-10d %-15d %-15d %-15d %-15d\n",
                    n, c3, c2A, c2B, c1);
        }
    }
}
