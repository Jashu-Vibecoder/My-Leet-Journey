class Solution {
    public int minDeletion(String s, int k) {

        HashMap<Character, Integer> map = new HashMap<>();

        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        ArrayList<Integer> list = new ArrayList<>(map.values());
        Collections.sort(list);
        int ctr = map.size() - k;
        
        int ans = 0;
        for (int i = 0; i < ctr; i++) {
            ans += list.get(i);
        }
        return ans;
    }
}
