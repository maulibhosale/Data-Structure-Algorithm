package Practice;

public class LeftRotateByOne {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30};

        int[] answer = new int[arr.length];
        answer[arr.length-1] = arr[0];
        int j = 0;

        for (int i = 1; i < arr.length; i++) {
            answer[j] = arr[i];
            j++;
        }

        System.out.println(java.util.Arrays.toString(answer));
    }
}
