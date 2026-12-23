package Practice;

public class SingleNumber {

    public int singleNumber(int[] nums){
        int ans=0;
        for (int i = 0; i < nums.length; i++) {
            int count = 0;
            for (int j = 0; j < nums.length; j++) {
                if(i != j && nums[i] == nums[j]){
                    count ++;
                }
            }
            if(count==0){
                ans= nums[i];
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        SingleNumber s = new SingleNumber();
        int[] nums = {2, 1, 2, 1, 5};
        System.out.println(s.singleNumber(nums));
    }
}
