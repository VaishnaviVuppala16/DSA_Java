import java.util.*;

class RearrangePosNeg {
    void rearrange(int[] arr) {
        int n = arr.length;

        // Store positive and negative elements separately
        ArrayList<Integer> pos = new ArrayList<>();
        ArrayList<Integer> neg = new ArrayList<>();

        // Separate positive and negative elements
        for (int num : arr) {
            if (num >= 0) {
                pos.add(num);  // Store positive elements
            } else {
                neg.add(num);  // Store negative elements
            }
        }

        // Initialize pointers
        int i = 0, p = 0, q = 0;

        // Place positive and negative elements alternately
        while (p < pos.size() && q < neg.size()) {
            arr[i++] = pos.get(p++);  // Place positive element
            arr[i++] = neg.get(q++);  // Place negative element
        }

        // Copy remaining positive elements
        while (p < pos.size()) {
            arr[i++] = pos.get(p++);
        }

        // Copy remaining negative elements
        while (q < neg.size()) {
            arr[i++] = neg.get(q++);
        }
    }
}
