package Practice;

public class traversing {

    public int solution(int[] nums) {
        int sum = 0;

        for (int i = 0; i < nums.length; i++) {
            sum = sum + nums[i];
        }
        return sum;
    }

    public static void main(String[] args) {
        traversing t = new traversing();
        int[] nums = {10, 20, 30, 40, 50};
        int answer = t.solution(nums) ;
        System.out.println(answer);
    }
}
