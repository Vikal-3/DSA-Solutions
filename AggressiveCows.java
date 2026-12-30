import java.util.*;

// Aggressive Cows (GFG) - Binary Search on Answer
// Time: O(n log n + n * log(max distance)), Space: O(1)

class Solution {

    public boolean fun(int[] arr, int k, int g) {
        int cow = 1;
        int pos = arr[0];
        for (int i = 0; i < arr.length; i++) {
            int dist = arr[i] - pos;
            if (dist < g) {
                continue;
            }
            cow++;
            pos = arr[i];
        }

        if (cow >= k) {
            return true;
        } else {
            return false;
        }
    }

    public int aggressiveCows(int[] arr, int k) {
        int n = arr.length;
        Arrays.sort(arr);
        int low = 1;
        int high = arr[n - 1] - arr[0];
        int result = -1;
        while (low <= high) {
            int g = (low + high) / 2;
            if (fun(arr, k, g)) {
                result = g;
                low = g + 1;
            } else {
                high = g - 1;
            }
        }
        return result;
    }
}
