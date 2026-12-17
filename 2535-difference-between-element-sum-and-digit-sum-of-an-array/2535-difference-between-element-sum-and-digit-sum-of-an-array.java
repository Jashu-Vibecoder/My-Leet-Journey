class Solution {
    public int differenceOfSum(int[] nums) {
        int sum = 0;
        int dsum = 0;

        for (int i : nums) {
            sum = sum + i;
            if (i < 10) {
                dsum = dsum + i;
            } else {
                while (i > 0) {
                    dsum += i % 10;
                    i = i / 10;
                }

            }
        }
        return Math.abs(sum - dsum);
    }
}