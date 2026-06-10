import java.util.Arrays;

public class findMedian {
    public static double findMedian(int[] arr) {
        Arrays.sort(arr);
        int n = arr.length;
        if (n % 2 != 0) {
            return arr[n / 2];
        } else {
            return (arr[n / 2 - 1] + arr[n / 2]) / 2.0;
        }
    }

    public static void main(String[] args) {
        int[] odd = {3, 1, 4, 1, 5};
        int[] even = {7, 2, 10, 9};

        System.out.println("Odd length median: " + findMedian(odd));
        System.out.println("Even length median: " + findMedian(even));
    }
}