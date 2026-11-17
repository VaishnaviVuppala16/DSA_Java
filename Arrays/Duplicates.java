
import java.util.*;

class Duplicates{

    public int findDuplicate(int[] nums) {

        int n = nums.length - 1; // Get maximum number (array length - 1)

        int sum = 0; // Initialize sum

        for (int i = 0; i <= n; i++) { // Traverse the array

            sum = sum + nums[i]; // Add each element to sum
        }

        int res = (n * (n + 1)) / 2; // Expected sum from 1 to n

        return sum - res; // Return duplicate number
    }
}

public class Main {
    public static void main(String[] args) {

        int[] nums = {1, 3, 4, 2, 2}; // Input array

        Duplicates obj = new Duplicate(); // Create Solution object

        int result = obj.findDuplicate(nums); // Call the method

        System.out.println(result); // Print duplicate number
    }
}
