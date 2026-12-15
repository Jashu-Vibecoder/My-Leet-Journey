class Solution {
    public String restoreString(String s, int[] indices) {
        int n=s.length();
        char[]  ss=new char[n];

        for(int i=0;i<n;i++){
            int x=indices[i];
            ss[x]=s.charAt(i);
        }
        String str=new String(ss);

        return str;
    }
}

