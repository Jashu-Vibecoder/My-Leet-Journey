class Solution {
    public int smallestNumber(int n) {
        if(n==1){
            return 1;
        }else if(n>1 && n<=3){
            return 3 ;
        }else if( n>3 && n<=7){
            return 7;
        }else if( n>7 && n<=15 ){
            return 15;
        }else if( n>15 && n<=31 ){
            return 31;
        }else if( n> 31 && n<=63 ){
            return 63 ;
        }else if( n>63 && n<=127 ){
            return 127 ;
        }else if( n>127 && n<=255 ){
            return 255 ;
        }else if( n>255 && n<=511 ){
            return 511;
        }else if( n>511 && n<=1023 ){
            return 1023;
        }
        return 0;
    }
}