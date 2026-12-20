class Solution {
    public void rotate(int[] nums, int k) {
        int[] sol = new int[nums.length];
        k = k % nums.length;
        int j = 0;
        for (int i = nums.length - k; i < nums.length; i++) {
            sol[j] = nums[i];
            j++;
        }
        for (int i = 0; i < nums.length - k; i++) {
            sol[j] = nums[i];
            j++;
        }
        for (int i = 0; i < nums.length; i++) {
            nums[i] = sol[i];
        }
    }
}