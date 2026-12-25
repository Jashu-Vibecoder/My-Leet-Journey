class Solution {
    public String reversePrefix(String s, int k) {
        StringBuilder st=new StringBuilder(s);
        StringBuilder ans=new StringBuilder(st.substring(0,k));
        ans.reverse();
        ans.append(st.substring(k,s.length()));
        return ans.toString();
    }
}