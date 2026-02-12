import java.util.*;
public class armstrongNumberInRange {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int start = scn.nextInt();
        int end = scn.nextInt();

        for (int n = start; n <= end; n++) {
            int sum = 0;
            int originalNumber = n;
            int digits = String.valueOf(n).length();

            while (n > 0) {
                int digit = n % 10;
                sum += Math.pow(digit, digits);
                n /= 10;
            }

            if (sum == originalNumber) {
                System.out.println(originalNumber);
            }
            n = originalNumber; // Reset n for the next iteration
        }
    }
    
}
