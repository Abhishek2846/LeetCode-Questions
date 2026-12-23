
class Solution {

    public long helper(int[] arr, int hourly) {
        long total = 0;

        for (int i = 0; i < arr.length; i++) {
            total += (arr[i] + hourly - 1) / hourly;
        }

        return total;
    }

    public int minEatingSpeed(int[] piles, int h) {

        int max = piles[0];

        for (int i = 1; i < piles.length; i++) {
            if (piles[i] > max) {
                max = piles[i];
            }
        }

        int low = 1;
        int high = max;
        int ans = Integer.MAX_VALUE;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            long total_hrs = helper(piles, mid);

            if (total_hrs <= h) {
                ans = mid;
                high = mid - 1;
            } 
            else {
                low = mid + 1;
            }
        }

        return ans;
    }
}
