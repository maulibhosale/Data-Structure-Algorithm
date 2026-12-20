package Practice;

public class MoveZeros {

    public int[] solution(int[] arr) {
        int[] answer = new int[arr.length];
        int j = 0;

        for (int i = 0; i < arr.length; i++) {
            if(arr[i]!=0){
                answer[j] = arr[i];
                j++;
            }
        }
        return answer;
    }

    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12};
        MoveZeros m = new MoveZeros();
        int[] answer = m.solution(arr);
        System.out.println(java.util.Arrays.toString(answer));
    }
}
