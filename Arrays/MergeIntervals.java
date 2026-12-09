
import java.util.*;

class Solution {
    public int[][] merge(int[][] intervals) {

        // Step 1: Sort intervals based on starting value
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        // Step 2: Create an ArrayList to store merged intervals
        ArrayList<int[]> list = new ArrayList<>();

        // Step 3: Iterate through all intervals
        for (int i = 0; i < intervals.length; i++) {

            // Step 4: Check whether the list is empty
            // OR the current interval does not overlap with the previous one
            if (list.isEmpty() ||
                list.get(list.size() - 1)[1] < intervals[i][0]) {

                // Add the current interval
                list.add(intervals[i]);
            }
            else {

                // Step 5: Merge overlapping intervals
                // Update the ending value with the maximum ending value
                list.get(list.size() - 1)[1] =
                    Math.max(list.get(list.size() - 1)[1],
                             intervals[i][1]);
            }
        }

        // Step 6: Convert ArrayList into a 2D array and return
        return list.toArray(new int[list.size()][]);
    }
}
