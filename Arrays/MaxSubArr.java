//Kadane's Algorithm
import java.util.Scanner;

public class MaxSubArr {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int ms = Integer.MIN_VALUE; // Maximum subarray sum
        int cs = 0;                 // Current subarray sum

        for (int i = 0; i < arr.length; i++) {
            cs = cs + arr[i];       // Add current element

            ms = Math.max(ms, cs);  // Update maximum sum

            if (cs < 0) {
                cs = 0;             // Reset current sum
            }
        }

        System.out.println("Maximum Subarray Sum: " + ms);

        sc.close();
    }
}
