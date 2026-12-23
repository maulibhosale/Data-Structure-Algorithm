package Practice;

public class MissingNumber {

    public int solution(int[] arr){
        int n = arr.length + 1;
        int total = n * (n + 1) / 2;
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }
        return total - sum;
    }

    public static void main(String[] args) {
        int[] arr = {3, 0, 1};
        MissingNumber mn = new MissingNumber();
        System.out.println(mn.solution(arr));
    }
}
