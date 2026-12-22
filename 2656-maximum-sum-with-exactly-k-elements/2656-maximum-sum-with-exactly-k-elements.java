class Solution {
    public int maximizeSum(int[] nums, int k) {
        int max=Integer.MIN_VALUE;

        for(int i=0;i<nums.length;i++){
            max=Math.max(max,nums[i]);
        }
        int ans=0;
        while(k>0){
            ans=ans+max;
            max++;
            k--;
        }
       
        
        return ans;
    }
}

/**
k=3 ans= max
k=2 ans=max+max+1
k=1 ans=max+max+max+1
 */