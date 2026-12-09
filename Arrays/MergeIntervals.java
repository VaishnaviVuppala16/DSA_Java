
import java.util.*;

public class MergeIntervals {

    public static int[][] merge(int[][] intervals) {

        // Step 1: Sort intervals based on starting value
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        // Step 2: Create an ArrayList to store merged intervals
        ArrayList<int[]> list = new ArrayList<>();

        // Step 3: Iterate through all intervals
        for (int i = 0; i < intervals.length; i++) {

            // Step 4: Check whether the list is empty
            // OR current interval does not overlap with previous interval
            if (list.isEmpty() ||
                list.get(list.size() - 1)[1] < intervals[i][0]) {

                // Add current interval
                list.add(intervals[i]);
            }
            else {

                // Step 5: Merge overlapping intervals
                list.get(list.size() - 1)[1] =
                    Math.max(list.get(list.size() - 1)[1],
                             intervals[i][1]);
            }
        }

        // Step 6: Convert ArrayList into a 2D array
        return list.toArray(new int[list.size()][]);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Take number of intervals
        System.out.print("Enter number of intervals: ");
        int n = sc.nextInt();

        int[][] intervals = new int[n][2];

        // Take interval values at runtime
        System.out.println("Enter starting and ending values:");

        for (int i = 0; i < n; i++) {
            intervals[i][0] = sc.nextInt();
            intervals[i][1] = sc.nextInt();
        }

        // Call merge method
        int[][] result = merge(intervals);

        // Print merged intervals
        System.out.println("Merged intervals:");

        for (int i = 0; i < result.length; i++) {
            System.out.println(
                "[" + result[i][0] + ", " + result[i][1] + "]"
            );
        }

        sc.close();
    }
}
