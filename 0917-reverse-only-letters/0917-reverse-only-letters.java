class Solution {
    public String reverseOnlyLetters(String s) {
        int i=0;
        int j = s.length() - 1;

        char[] arr = s.toCharArray();
       while(i<j){
            if( !Character.isLetter(s.charAt(j))){
                j--;
                continue;
                
            }else if(!Character.isLetter(s.charAt(i))){
                i++;
            }else{
           
                char temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

                i++;
                j--;
            }    
            
        }
        String str = String.valueOf(arr);

        return str;
    }
}