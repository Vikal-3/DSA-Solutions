class Solution {
    public int findCeil(int[] arr, int x) {
        int low = 0;
        int high = arr.length - 1;
        int ans = -1;

        while (low <= high) {
            int g = (low + high) / 2;

            if (arr[g] >= x) {
                ans = g;
                high = g - 1;
            } else {
                low = g + 1;
            }
        }
        return ans;
    }
}
