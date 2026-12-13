class Solution {
    public long maxProduct(int[] nums) {
        long a=0;
        long b=0;

        for(int i=0;i<nums.length;i++){
            long x=Math.abs(nums[i]);
            if(x>=a){
                b=a;
                a=x;
                
            }else if(x<=a && x>=b){
                b=x;
            }
        }
        return (long)(a*b*100000);
    }
}