package Practice;

public class Largest {
    public int findLargest(int[] arr) {
        int ans = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if(ans<arr[i]){
                ans = arr[i];
            }
        }
        return ans;
    }

    static void main(String[] args) {
        int[] arr = {-5, -2, -10, -1};
        Largest l = new Largest();
        System.out.println(l.findLargest(arr));
    }
}
