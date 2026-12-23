package Practice;

public class RemoveDuplicates {

    public int removeDuplicates(int[] nums) {
        int ans = 1;
        int index = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i-1] == nums[i] ) {
            }
            else {
                nums[index] = nums[i];
                index ++;
                ans++;
            }
        }
        for (int i = index; i < nums.length; i++) {
            nums[i] = 0;
        }
        return ans;
    }

    static void main(String[] args) {
        int[] nums = {0,0,1,1,1,2,2,3,3,4};
        RemoveDuplicates rd = new RemoveDuplicates();
        System.out.println(rd.removeDuplicates(nums));
    }
}
