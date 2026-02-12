import java.util.Scanner;
public class HourglassPattern {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the number of rows: ");
            int n = sc.nextInt();
            
            // Upper part of the hourglass
            // for (int i = n; i >= 1; i--) {
            //     for (int j = 1; j <= n - i; j++) {  // Print leading spaces
            //         System.out.print("  ");
            //     }
            //     for (int j = 1; j <= i; j++) { // Print numbers
            //         System.out.print(j + " ");
            //     }
            //     for(int j = i - 1; j >= 1; j--) { // Print decreasing numbers
            //         System.out.print(j + " ");
            //     }
            //     System.out.println();
            // }
            
            // for upper * pattern
            for(int i = n; i>=1; i--){
                for(int s=0; s<n-i; s++){
                    System.out.print("  "); // Print spaces for right alignment
                }
                for(int j=1; j<= 2*i-1; j++){
                    System.out.print("* ");
                }
                System.out.println();
            }


            // Lower part of the hourglass
            // for (int i = 2; i <= n; i++) {
            //     for (int j = 1; j <= n - i; j++) {  // Print leading spaces
            //         System.out.print("  ");
            //     }
            //     for (int j = 1; j <= i; j++) { // Print numbers
            //         System.out.print(j + " ");
            //     }
            //     for(int j = i - 1; j >= 1; j--) { // Print decreasing numbers
            //         System.out.print(j + " ");
            //     }
            //     System.out.println();
            // }

            // for lower * pattern
            for(int i = 2; i<=n; i++){
                for(int s=0; s<n-i; s++){
                    System.out.print("  "); // Print spaces for right alignment
                }
                for(int j=1; j<= 2*i-1; j++){
                    System.out.print("* ");
                }
                System.out.println();
            }

        }    
    }
}
