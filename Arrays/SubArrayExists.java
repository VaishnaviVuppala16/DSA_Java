import java.util.*;

class SubArrayExists {

    // Function to check whether a zero-sum subarray exists
    public boolean subArrayExists(int arr[]) {

        int cs = 0;

        // Store previously calculated prefix sums
        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {

            // Calculate current prefix sum
            cs += arr[i];

            // If sum becomes zero, subarray exists
            if (cs == 0) {
                return true;
            }

            // Check whether the same prefix sum appeared before
            if (set.contains(cs)) {
                return true;
            }

            // Store the current prefix sum
            set.add(cs);
        }

        return false;
    }

    // Driver code
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read array size
        int n = sc.nextInt();

        int arr[] = new int[n];

        // Read array elements
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Create object
        SubArrayExists obj = new SubArrayExists();

        // Call function and print result
        System.out.println(obj.subArrayExists(arr));

        sc.close();
    }
}
