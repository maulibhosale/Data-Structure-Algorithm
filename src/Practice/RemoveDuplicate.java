package Practice;

public class RemoveDuplicate {

    public int[] solution(int[] arr) {
        int[] answer = new int[arr.length];
        answer[0] = arr[0];
        int j = 1;

        for (int i = 1; i < arr.length; i++) {
            if(arr[i] != arr[i-1]){
                answer[j] = arr[i];
                j++;
            }
        }

        return answer;
    }

    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 2, 3, 4, 4, 5};

        RemoveDuplicate rd = new RemoveDuplicate();
        int[] answer = rd.solution(arr);
        System.out.println(java.util.Arrays.toString(answer));
    }
}
