
import java.util.Scanner;

class MinJumps {

    static int minJumps(int[] arr) {

        int fe = 0, ce = 0, j = 0;
        // fe = Farthest reachable index
        // ce = Current jump boundary
        // j  = Number of jumps

        for (int i = 0; i < arr.length - 1; i++) {
            // Traverse until the second-last index

            fe = Math.max(fe, i + arr[i]);
            // Update the farthest reachable index

            if (fe <= i) {
                // Check whether we are stuck if any zeroes are there or not
                return -1;
            }

            if (i == ce) {
                // Check whether current jump boundary is reached

                ce = fe;
                // Update boundary for the next jump

                j++;
                // Increment the jump count
            }
        }

        return j;
        // Return minimum number of jumps
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            // Read each array element
        }

        int result = minJumps(arr);
        // Call the minJumps method

        System.out.println("Minimum jumps: " + result);

        sc.close();
    }
}
