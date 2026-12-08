
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long[] pref = new long[n];
        pref[0] = nums[0];

        for (int i = 1; i < n; i++) {
            pref[i] = pref[i - 1] + nums[i];
        }

        long[] suff = new long[n];
        suff[n - 1] = nums[n - 1];

        for (int i = n - 2; i >= 0; i--) {
            suff[i] = suff[i + 1] + nums[i];
        }

        long min = Integer.MAX_VALUE;
        int idx = -1;

        for (int i = 0; i < n; i++) {

            long leftAvg = pref[i] / (i + 1);

            long rightAvg = 0;

            if (i != n - 1) {
                rightAvg = (suff[i] - nums[i]) / (n - i - 1);
            }

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < min) {
                min = diff;
                idx = i;
            }
        }

        return idx;
    }
}
