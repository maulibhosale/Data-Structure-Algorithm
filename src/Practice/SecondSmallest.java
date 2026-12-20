package Practice;

public class SecondSmallest {

    public int solution(int[] arr){
        int smallest = arr[0];
        int sndsmall = Integer.MAX_VALUE;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] <smallest) {
                sndsmall = smallest;
                smallest = arr[i];
            }
            else if (arr[i] < sndsmall && arr[i] > smallest) {
                sndsmall = arr[i];
            }
        }
        return sndsmall;
    }

    public static void main(String[] args) {
        SecondSmallest sn = new SecondSmallest();
        int[] arr = {45, 12, 78, 5, 30};
        System.out.println(sn.solution(arr));
    }
}
