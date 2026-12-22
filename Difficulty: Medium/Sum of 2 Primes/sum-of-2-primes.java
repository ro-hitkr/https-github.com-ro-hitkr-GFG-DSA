import java.util.ArrayList;
import java.util.Arrays;

class Solution {
    public static ArrayList<Integer> getPrimes(int n) {
        // Loop a from 2 up to n/2 so that a <= b is guaranteed
        for (int a = 2; a <= n / 2; a++) {
            int b = n - a;

            // Return the first pair where both are prime (smallest 'a')
            if (isPrime(a) && isPrime(b)) {
                return new ArrayList<>(Arrays.asList(a, b));
            }
        }

        // If no prime pair is found
        return new ArrayList<>(Arrays.asList(-1, -1));
    }

    // Helper function to check if a number is prime
    private static boolean isPrime(int num) {
        if (num < 2) return false;
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
}
