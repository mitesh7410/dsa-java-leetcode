class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long sum = 0;
        for (int val : nums) {
            sum += val;
        }

        long pre = 0;
        long min = Long.MAX_VALUE;
        int mIdx = 0;

        for (int i = 0; i < n; i++) {
            pre += nums[i];
            sum -= nums[i];

            long leftAvg = pre / (i + 1);
            long rightAvg = (i == n - 1) ? 0 : sum / (n - i - 1);
            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < min) {
                min = diff;
                mIdx = i;
            }
        }

        return mIdx;
    }
}