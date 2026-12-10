class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> pos = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            pos.put(nums[i], i);
        }
        for (int[] op : operations) {
            int idx = pos.remove(op[0]);
            nums[idx] = op[1];
            pos.put(op[1], idx);
        }
        return nums;
    }
}