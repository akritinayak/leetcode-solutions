
import java.util.*;

public class minimum_buckets {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter string:");
        String hamsters = sc.nextLine();

        char[] arr = hamsters.toCharArray();
        int n = arr.length;
        int count = 0;

        for(int i = 0; i < n; i++) {

            if(arr[i] == 'H') {

                //if buckets are already present
                if(i > 0 && arr[i-1] == 'B') {
                    continue;
                }

                if(i < n-1 && arr[i+1] == 'B') {
                    continue;
                }

                //if right is empty
                if(i < n-1 && arr[i+1] == '.') {
                    arr[i+1] = 'B';
                    count++;
                }

                //if left is empty
                else if(i > 0 && arr[i-1] == '.') {
                    arr[i-1] = 'B';
                    count++;
                }

                else {
                    System.out.println("Not possible!");
                    sc.close();
                    return;
                }
            }
        }

        System.out.println("Minimum buckets required: " + count);

        // Modified string
        System.out.println("Final arrangement: " + new String(arr));

        sc.close();
    }
}
