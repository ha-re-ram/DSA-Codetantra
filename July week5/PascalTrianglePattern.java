import java.util.Scanner;
public class PascalTrianglePattern {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the number of rows: ");
            int n = sc.nextInt();
            
            for (int i = 0; i < n; i++) {
                // Print leading spaces
                for (int j = 0; j < n - i - 1; j++) {
                    System.out.print("  ");
                }
                
                // Print numbers in Pascal's triangle
                int number = 1;
                for (int j = 0; j <= i; j++) {
                    System.out.print(number + " ");
                    number = number * (i - j) / (j + 1); // Calculate next number in the row
                }
                
                System.out.println(); // Move to the next line after each row
            }
        }
    }
}
