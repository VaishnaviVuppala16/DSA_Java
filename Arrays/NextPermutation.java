
import java.util.Scanner;

public class NextPermutation {

    public void nextPermutation(int[] nums) {

        int n = nums.length;
        int pivot = -1;

        // Step 1: Find pivot from right to left
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] < nums[i + 1]) {
                pivot = i;
                break;
            }
        }

        // Step 2: Find next greater element and swap
        if (pivot != -1) {
            for (int j = n - 1; j >= 0; j--) {
                if (nums[j] > nums[pivot]) {

                    int temp = nums[j];
                    nums[j] = nums[pivot];
                    nums[pivot] = temp;

                    break;
                }
            }
        }

        // Step 3: Reverse the suffix
        int l = pivot + 1;
        int h = n - 1;

        while (l <= h) {

            int temp = nums[l];
            nums[l] = nums[h];
            nums[h] = temp;

            l++;
            h--;
        }
    }

    // Driver Code
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] nums = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        NextPermutation obj = new NextPermutation();

        obj.nextPermutation(nums);

        System.out.println("Next Permutation:");

        for (int i = 0; i < n; i++) {
            System.out.print(nums[i] + " ");
        }

        sc.close();
    }
}
