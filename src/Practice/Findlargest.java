package Practice;

public class Findlargest {

    public int solution(int[] arr){
        int largest = arr[0];

        for (int i = 0; i < arr.length; i++) {
            if (arr[i]>largest) {
                largest = arr[i];
            }
        }
        return largest;
    }

    public static void main(String[] args) {
        Findlargest f = new Findlargest();
        int[] arr = {34, 12, 89, 45, 67, 23};
        System.out.println(f.solution(arr));
    }

}
