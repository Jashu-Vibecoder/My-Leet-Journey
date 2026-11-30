class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        ArrayList<Integer> small = new ArrayList<>();
        ArrayList<Integer> equal = new ArrayList<>();
        ArrayList<Integer> big = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > pivot) {
                big.add(nums[i]);
            } else if (nums[i] == pivot) {
                equal.add(nums[i]);
            } else {
                small.add(nums[i]);
            }

        }
        equal.addAll(big);
        small.addAll(equal);

        int[] arr = small.stream()
                .mapToInt(Integer::intValue)
                .toArray();

        return arr;
    }
}