package Practice;

public class SecondLargest {

    public int solution(int[] arr) {

        int largest = arr[0];
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
            }
            else if (arr[i] > secondLargest && arr[i] < largest) {
                secondLargest = arr[i];
            }
        }

        return secondLargest;
    }

    public static void main(String[] args) {

        SecondLargest s = new SecondLargest();

        int[] arr = {12, 12, 8, 7};

        System.out.println(s.solution(arr));
    }
}
