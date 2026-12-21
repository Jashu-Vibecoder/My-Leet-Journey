class Solution {
    public int minBitFlips(int start, int goal) {
        int ctr=0;
        
        while(start > 0 || goal > 0){
            if((((start>>0)&1)^((goal>>0)&1))==1){
                ctr++;
            }
            goal=goal>>1;
            start=start>>1;
        }
        return ctr;
    }
}