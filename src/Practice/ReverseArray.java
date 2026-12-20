package Practice;

public class ReverseArray {

    public int[] solution(int[] arr){
        int[] answer = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            answer[arr.length-1-i] = arr[i];
        }
        return answer;
    }

    public static void main(String[] args) {
        ReverseArray ra = new ReverseArray();
        int[] arr = {10, 20, 30, 40, 50};
        int[] answer = ra.solution(arr);
        System.out.print(java.util.Arrays.toString(answer));
    }
}
