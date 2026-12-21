class Solution {
    public int[] leftRightDifference(int[] nums) {
        int[] ans=new int[nums.length];
        int lsum=0;
        int rsum=0;
        int tsum=0;

        for(int i:nums){
            tsum=tsum+i;
        }
        for(int i=0;i<nums.length;i++){
            rsum=tsum-nums[i]-lsum;
            ans[i]=Math.abs(lsum-rsum);
            lsum+=nums[i];

        }
        return ans;
    }
}