import java.util.*;
public class DiamondPatternNumber {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the number of rows: ");
            int n = sc.nextInt();
            
            // Upper part of the diamond // also a palindromic pattern 
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= n - i; j++) {  // Print leading spaces
                    System.out.print("  ");
                }
                for (int j = 1; j <= i; j++) { // Print numbers
                    System.out.print(j + " ");
                }
                for(int j =i-1; j>=1; j--) { // Print decreasing numbers
                    System.out.print(j + " ");
                }
                System.out.println();
            }
            
            // Lower part of the diamond
            for (int i = n - 1; i >= 1; i--) {
                for (int j = 1; j <= n - i; j++) {  // Print leading spaces
                    System.out.print("  ");
                }
                for (int j = 1; j <= i; j++) { // Print numbers
                    System.out.print(j + " ");
                }
                for(int j = i - 1; j >= 1; j--) { // Print decreasing numbers
                    System.out.print(j + " ");
                }
                System.out.println();
            }
        }
    }
}