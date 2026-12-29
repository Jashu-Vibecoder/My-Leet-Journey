class Solution {
    public String convertToTitle(int n) {
 
        StringBuilder s= new StringBuilder();
        // s.append(map.get(m%26));

        while(n>0){
            n--;
            int r=n%26;
            s.append((char)('A'+r));
            n=n/26;
        }

        return s.reverse().toString();
    }
}