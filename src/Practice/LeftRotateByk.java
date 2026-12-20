package Practice;

public class LeftRotateByk {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        int k = 2;

        int[] sol = new int[arr.length];

        k = k % arr.length;

        int temp = k;
        int j = 0;

        for (int i = 0; i < arr.length - k; i++) {
            sol[i] = arr[temp];
            temp++;
        }

        for (int i = arr.length - k; i < arr.length; i++) {
            sol[i] = arr[j];
            j++;
        }

        System.out.println(java.util.Arrays.toString(sol));
    }
}