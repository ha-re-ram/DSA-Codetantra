import java.util.Scanner;
public class countPrimeRange {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int start = scn.nextInt();
        int end = scn.nextInt();
        int primeCount = 0;

        for (int n = start; n <= end; n++) {
            int count = 0;
            for (int i = 1; i <= n; i++) {
                if (n % i == 0) {
                    count++;
                }
            }
            if (count == 2) {
                primeCount++;
            }
        }
        System.out.println("Total prime numbers in range: " + primeCount);
    }
}
