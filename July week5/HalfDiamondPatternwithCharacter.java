import java.util.*;
public class HalfDiamondPatternwithCharacter {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the number of rows: ");
            int n = sc.nextInt();
            
            //if remove the space in the print statement, it will be a half diamond pattern in the right alignment

            // Upper part of the half diamond
            for (int i = 1; i <= n; i++) {
                for (int s = 1; s <= n-i; s++) {  // Print leading spaces
                    System.out.print("  ");
                }
                char ch = 'A'; // Starting character
                for (int j = 1; j <= i; j++) { // Print numbers
                    System.out.print(ch + " ");
                    ch++; // Move to the next character
                }
                System.out.println();
            }
            //lower part of the half diamond
            for (int i = n - 1; i >= 1; i--) {
                for (int s = 1; s <= n - i; s++) {  // Print leading spaces
                    System.out.print("  ");
                }
                char ch = 'A'; // Reset character for lower part
                for (int j = 1; j <= i; j++) { // Print numbers
                    System.out.print(ch + " ");
                    ch++; // Move to the next character
                }
                System.out.println();
            }
        }
    }
}
