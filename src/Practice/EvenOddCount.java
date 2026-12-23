package Practice;

public class EvenOddCount {
    public void countEvenOdd(int[] arr) {
        int even = 0;
        int odd = 0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]%2==0){
                even++;
            }
            else{
                odd++;
            }
        }
        System.out.println("Even: "+even);
        System.out.println("Odd: "+odd);
    }

    static void main(String[] args) {
        int[] arr = {2, 4, 6, 8};
        EvenOddCount co = new EvenOddCount();
        co.countEvenOdd(arr);
    }
}
