class Solution {
    public int balancedStringSplit(String s) {

        int ctr=0;
        int count=0;

        for(char c:s.toCharArray()){
            if(c=='L'){
                ctr++;
            }else{
                ctr--;
            }

            if(ctr==0){
                count++;
            }
        }

        return count;
    }
}