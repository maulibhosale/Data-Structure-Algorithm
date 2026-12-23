package Practice;

public class ArraySum {
    public int sumArray(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum;
    }

    static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        ArraySum as = new ArraySum();
        System.out.println(as.sumArray(arr));
    }
}
