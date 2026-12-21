import java.util.*;

class GetPairs {

    public static ArrayList<ArrayList<Integer>> getPairs(int[] arr) {

        int l = 0; // Left pointer
        int r = arr.length - 1; // Right pointer

        Arrays.sort(arr); // Sort the array in ascending order

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>(); // Stores unique pairs

        // Continue until both pointers meet
        while(l < r) {

            int sum = arr[l] + arr[r]; // Calculate sum of two elements

            // If sum is zero, we found a pair
            if(sum == 0) {

                ArrayList<Integer> pair = new ArrayList<>(); // Create a new pair

                pair.add(arr[l]); // Add left element
                pair.add(arr[r]); // Add right element

                ans.add(pair); // Add pair to the answer

                int lv = arr[l]; // Store current left value

                // Skip duplicate left elements
                while(l < r && arr[l] == lv) {
                    l++;
                }

                int rv = arr[r]; // Store current right value

                // Skip duplicate right elements
                while(l < r && arr[r] == rv) {
                    r--;
                }
            }

            // If sum is negative, increase left pointer
            else if(sum < 0) {
                l++;
            }

            // If sum is positive, decrease right pointer
            else {
                r--;
            }
        }

        return ans; // Return all unique pairs
    }
}
