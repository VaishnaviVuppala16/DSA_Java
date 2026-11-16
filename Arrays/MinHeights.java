
import java.util.Arrays;
import java.util.Scanner;

class MinHeights {

    public int getMinDiff(int[] arr, int k) {

        int n = arr.length; // Find the number of towers

        Arrays.sort(arr); // Sort the array in ascending order

        if (n == 1) {
            return 0; // Only one tower, so difference is 0
        }

        int small = arr[0] + k; // Increase the smallest tower

        int big = arr[n - 1] - k; // Decrease the largest tower

        int ans = arr[n - 1] - arr[0]; // Initially calculate maximum difference

        for (int i = 1; i < n; i++) { // Check every possible split position

            if (arr[i] - k < 0) { // Check if height becomes negative
                continue; // Skip this iteration
            }

            int mini = Math.min(small, arr[i] - k); // Find minimum height

            int maxi = Math.max(big, arr[i - 1] + k); // Find maximum height

            ans = Math.min(ans, maxi - mini); // Update minimum difference
        }

        return ans; // Return the final minimum difference
    }

    // ---------------- DRIVER CODE ----------------

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in); // Create Scanner object

        int n = sc.nextInt(); // Read number of towers

        int k = sc.nextInt(); // Read the value of k

        int[] arr = new int[n]; // Create an array of size n

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt(); // Read tower heights
        }

        MinHeights obj = new MinHeights(); // Create Solution object

        int result = obj.getMinDiff(arr, k); // Call getMinDiff method

        System.out.println(result); // Print minimum difference

        sc.close(); // Close Scanner
    }
}
