import java.util.Scanner;
// This program moves all zeros in an array to the end while maintaining the order of non-zero elements.
public class moveAllZeroEndArray {
    public static void main(String[] args) {
        try (Scanner scn = new Scanner(System.in)) {
            System.out.print("Enter the size of the array: ");
            int n = scn.nextInt();
            int[] arr = new int[n];
            
            System.out.println("Enter the elements of the array: ");
            for (int i = 0; i < n; i++) {
                arr[i] = scn.nextInt();
            }
            
            int count = 0; // Count of non-zero elements
            for (int i = 0; i < n; i++) {
                if (arr[i] != 0) {
                    arr[count++] = arr[i]; // Move non-zero elements to the front
                }
            }
            
            // Fill remaining positions with zeros
            while (count < n) {
                arr[count++] = 0;
            }
            
            System.out.println("Array after moving all zeros to the end:");
            for (int num : arr) {
                System.out.print(num + " ");
            }
        }
    }
}
