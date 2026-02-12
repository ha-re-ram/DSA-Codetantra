import java.util.Scanner;

public class AmicableNumbers {
    
    // Function to find sum of proper divisors
    public static int sumOfDivisors(int n) {
        int sum = 0;
        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0) {
                sum += i;
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        // Input two numbers
        try (Scanner sc = new Scanner(System.in)) {
            // Input two numbers
            System.out.print("Enter first number: ");
            int a = sc.nextInt();
            
            System.out.print("Enter second number: ");
            int b = sc.nextInt();
            
            // Check amicable condition
            if (sumOfDivisors(a) == b && sumOfDivisors(b) == a) {
                System.out.println(a + " and " + b + " are Amicable Numbers");
            } else {
                System.out.println(a + " and " + b + " are NOT Amicable Numbers");
            }
        }
    }
}
