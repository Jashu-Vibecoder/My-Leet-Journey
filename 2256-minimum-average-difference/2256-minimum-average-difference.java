class Solution {
    public int minimumAverageDifference(int[] nums) {
        long n = nums.length;
        if (n == 0) {
            return 0;
        }
        long tsum = 0;
        for (int i : nums) {
            tsum += i;
        }
        ;
        long lsum = 0;
        long rsum = tsum;
        long min = Integer.MAX_VALUE;
        long ans = -1;
        long ravg = 0;
        for (int i = 0; i < n; i++) {
            lsum += nums[i];
            rsum -= nums[i];
            long lavg = lsum / (i + 1);
            if ((n - i - 1) == 0) {
                ravg = 0;
            } else {
                ravg = rsum / (n - i - 1);
            }

            long diff = Math.abs(lavg - ravg);
            if (diff < min) {
                ans = i;
            }
            min = Math.min(min, diff);


        }

        return (int)ans;
    }
}