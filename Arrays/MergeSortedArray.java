
import java.util.Scanner;
import java.util.Arrays;

public class MergeSortedArray {

    public static int[] merge(int[] nums1, int m, int[] nums2, int n) {

        int i = m - 1;          // Last valid element in nums1
        int j = n - 1;          // Last element in nums2
        int k = m + n - 1;      // Last position in nums1

        while (i >= 0 && j >= 0) {

            if (nums1[i] > nums2[j]) {

                nums1[k] = nums1[i];  // Place larger element at the end
                i--;
                k--;

            } else {

                nums1[k] = nums2[j];  // Place larger element at the end
                j--;
                k--;
            }
        }

        // Copy remaining elements from nums2
        while (j >= 0) {

            nums1[k] = nums2[j];
            j--;
            k--;
        }

        return nums1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read nums1 elements (including zeros)
        System.out.println("Enter nums1 elements:");
        String[] input1 = sc.nextLine().trim().split("\\s+");

        int[] nums1 = new int[input1.length];

        for (int x = 0; x < input1.length; x++) {
            nums1[x] = Integer.parseInt(input1[x]);
        }

        // Read number of valid elements in nums1
        System.out.println("Enter number of valid elements in nums1:");
        int m = sc.nextInt();

        // Read nums2 elements
        System.out.println("Enter number of elements in nums2:");
        int n = sc.nextInt();

        int[] nums2 = new int[n];

        for (int x = 0; x < n; x++) {
            nums2[x] = sc.nextInt();
        }

        // Call merge function
        int[] result = merge(nums1, m, nums2, n);

        // Print merged array
        System.out.println("Merged array: " + Arrays.toString(result));

        sc.close();
    }
}
