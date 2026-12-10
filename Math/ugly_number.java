import java.util.*;

class ugly_number{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter a,b,c=");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();

        System.out.println("Enter n=");
        int n=sc.nextInt();

        int count = 0;

        for(int i = 1; i < 1000; i++) {
            if(i % a == 0 || i % b == 0 || i % c == 0) {
                count++;

            if(count == n) {
                System.out.println("The ugly number at position " + n + " is- " + i);
                break;
            }
        }
        }
    }
}