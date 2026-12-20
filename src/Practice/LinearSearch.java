package Practice;

public class LinearSearch {

    public int solution(int[] arr, int target) {

        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==target) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 20, 40};;
        int target = 20;

        LinearSearch ls = new LinearSearch();
        int answer = ls.solution(arr, target);
        System.out.println(answer);
    }

}
