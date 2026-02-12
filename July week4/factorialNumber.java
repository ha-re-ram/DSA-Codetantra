import java.util.Scanner;
public class factorialNumber {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();
        
        // Brute force approach
        int fact = 1;
        for(int i = 1; i <= n; i++) {
            fact *= i;
        }
        System.out.println(fact); // print n! (factorial of n) = 1*2*3*...*n
        
        // Direct approach using recursion
        // System.out.println(factorial(n));
    }

    // public static int factorial(int n) {
    //     if (n == 0 || n == 1) {
    //         return 1;
    //     }
    //     return n * factorial(n - 1);
    // }
}
