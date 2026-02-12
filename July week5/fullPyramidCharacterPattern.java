import java.util.Scanner;
public class fullPyramidCharacterPattern {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the number of rows: ");
            int n = sc.nextInt();
            char ch = 'A';
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= n - i; j++) {  // Print leading spaces
                    System.out.print("  ");
                }
                for (int j=1; j<= 2*i-1; j++) { // Print characters
                    System.out.print(ch + " ");
                    ch++; // Move to the next character
                    if (ch > 'Z')  // Reset character after 'Z'
                        ch = 'A';
                }
                System.out.println();
            }
        }
    }
}
