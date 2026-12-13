class Solution {
    public String replaceDigits(String s) {
        int m=s.length();
        StringBuilder sb = new StringBuilder(s);

        for(int i=0;i<m;i+=2){
            if((i+1)>=m){break;}
            char s1=sb.charAt(i);
            int n = sb.charAt(i+1) - '0';
            char c= (char)(s1+n);

            sb.setCharAt(i+1,c);
            
            
        }
     return sb.toString();   
    }
}