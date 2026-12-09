class Solution {
    public int[] separateDigits(int[] nums) {

        List<Integer> list = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            String digit = String.valueOf(nums[i]);
            for (int j = 0; j < digit.length(); j++) {
                list.add(digit.charAt(j) - '0');
            }
        }

        int[] ans = list.stream()
                .mapToInt(Integer::intValue)
                .toArray();

        return ans;
    }
}