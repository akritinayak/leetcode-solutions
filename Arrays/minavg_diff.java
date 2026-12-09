
import java.util.*;

public class minavg_diff {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter no. of elements:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        long minDiff = Long.MAX_VALUE;
        int ans = 0;

        for(int x = 0; x < n; x++) {

            long sum1 = 0;
            long sum2 = 0;

            // Calculate left sum
            for(int i = 0; i <= x; i++) {
                sum1 += arr[i];
            }

            // Calculate right sum
            for(int i = x+1; i < n; i++) {
                sum2 += arr[i];
            }

            long avg1 = sum1 / (x+1);

            long avg2 = 0;

            if(x != n-1) {
                avg2 = sum2 / (n-x-1);
            }

            long diff = Math.abs(avg1 - avg2);

            if(diff < minDiff) {
                minDiff = diff;
                ans = x;
            }
        }

        System.out.println("Minimum average difference index = " + ans);
        System.out.println("Minimum difference = " + minDiff);

        sc.close();
    }
}
