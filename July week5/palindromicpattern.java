import java.util.Scanner;
public class palindromicpattern {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the number of rows: ");
            int n = sc.nextInt();
            
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= n - i; j++) {  // Print leading spaces
                    System.out.print("  ");
                }
                for (int j = 1/* 2 */; j <= i; j++) { // Print increasing numbers
                    System.out.print(j +" ");
                }
                for (int j = i - 1 /* i */; j >= 1; j--) { // Print decreasing numbers
                    System.out.print(j + " ");
                }
                System.out.println();
            }
        }
    }
}
