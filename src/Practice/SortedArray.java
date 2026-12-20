package Practice;

public class SortedArray {

    public boolean solution(int[] arr) {

        for (int i = 0; i < arr.length-1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        SortedArray sa = new SortedArray();
        int[] arr = {10, 20, 30, 15, 50};
        System.out.println(sa.solution(arr));
    }
}
