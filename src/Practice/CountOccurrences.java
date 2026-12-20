package Practice;

public class CountOccurrences {

    public int solution(int[] arr, int target) {
        int occurence = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]==target) {
                occurence++;
            }
        }
        return occurence;
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 20, 40, 20};
        int target = 20;

        CountOccurrences co= new CountOccurrences();
        int answer = co.solution(arr, target);
        System.out.println(answer);
    }
}
