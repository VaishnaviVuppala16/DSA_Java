import java.util.Scanner;
class Solution {
    public int findDuplicate(int[] nums) {
        int slow=0; // Initialize slow pointer
        int fast=0; // Initialize fast pointer
        while(true) { // First loop: Find meeting point
            slow=nums[slow]; // Move slow by one step
            fast=nums[nums[fast]]; // Move fast by two steps
            if(slow==fast) { // Check if both pointers meet
                break; // Exit the loop
            }
        }
        slow=0; // Reset slow to starting index
        while(slow!=fast) { // Second loop: Find cycle entrance
            slow=nums[slow]; // Move slow by one step
            fast=nums[fast]; // Move fast by one step
        }
        return slow; // Return duplicate number
    }
}
public class FloydAlgoDupli {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); // Create Scanner object
        System.out.print("Enter array size: "); // Read array size
        int n=sc.nextInt(); // Store array size
        int[] nums=new int[n]; // Create array
        System.out.println("Enter array elements:"); // Read elements
        for(int i=0;i<n;i++) { // Traverse array
            nums[i]=sc.nextInt(); // Read each element
        }
        Solution obj=new Solution(); // Create Solution object
        int result=obj.findDuplicate(nums); // Find duplicate
        System.out.println("Duplicate number: "+result); // Print result
        sc.close(); // Close Scanner
    }
}
