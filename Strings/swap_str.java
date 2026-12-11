import java.util.*;

public class swap_str{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter string-");
        String s=sc.nextLine();

        System.out.println("Enter no. of swaps-");
        int m=sc.nextInt();

        int[][] pairs=new int[m][2];

        System.out.println("Enter pairs-");
        for(int i=0;i<m;i++){
            for(int j=0;j<2;j++){
                pairs[i][j]=sc.nextInt();
            }
        }

        char[] arr = s.toCharArray();

for(int i = 0; i < m; i++) {
    int a = pairs[i][0];
    int b = pairs[i][1];

    char temp = arr[a];
    arr[a] = arr[b];
    arr[b] = temp;
}

System.out.println("String after swapping-");
System.out.println(new String(arr));

    }
}
