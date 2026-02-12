import java.util.Scanner;
public class HollowSquarePattern {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the size of the square: ");
            int n = sc.nextInt();
            
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= n; j++) {
                    if (i == 1 || i == n || j == 1 || j == n) {
                        System.out.print("* "); // Print border
                    } else {
                        System.out.print("  "); // Print space for hollow part
                    }
                }
                System.out.println(); // Move to the next line after each row
            }
        }
    }
}
