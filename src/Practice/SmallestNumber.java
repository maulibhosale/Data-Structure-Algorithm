package Practice;

public class SmallestNumber {

    public int solution(int[] arr){
        int smallest = arr[0];

        for (int i = 0; i < arr.length; i++) {
            if (arr[i]<smallest) {
                smallest = arr[i];
            }
        }
        return smallest;
    }

    public static void main(String[] args) {
        SmallestNumber sn = new SmallestNumber();
        int[] arr = {45, 12, 78, 5, 30};
        System.out.println(sn.solution(arr));
    }
}
