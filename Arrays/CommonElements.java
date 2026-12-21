import java.util.*;

class CommonElements {
    public ArrayList<Integer> commonElements(int[] a, int[] b, int[] c) {

        ArrayList<Integer> ans = new ArrayList<>(); // Stores common elements

        int i = 0, j = 0, k = 0; // Three pointers for three arrays

        // Continue until any one array reaches its end
        while(i < a.length && j < b.length && k < c.length) {

            // Check whether all three elements are equal
            if(a[i] == b[j] && b[j] == c[k]) {

                // Check whether the element is not already added
                if(ans.isEmpty() || ans.get(ans.size()-1) != a[i]) {
                    ans.add(a[i]); // Add the common element
                }

                i++; // Move pointer of array a
                j++; // Move pointer of array b
                k++; // Move pointer of array c
            }

            // Move i if a[i] is smallest
            else if(a[i] < b[j]) {
                i++;
            }

            // Move j if b[j] is smallest
            else if(b[j] < c[k]) {
                j++;
            }

            // Otherwise move k
            else {
                k++;
            }
        }

        return ans; // Return the common elements
    }
}
