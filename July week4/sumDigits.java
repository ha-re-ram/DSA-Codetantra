
import java.util.Scanner;

public class sumDigits {
    public static void main(String[] args){
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();
        
        int sum = 0;
        while(n>0){
            int digit = n % 10;
            sum = digit + sum;
            n = n / 10;
        }
        System.out.println(sum);
    }
}
