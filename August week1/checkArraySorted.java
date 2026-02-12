
import java.util.Scanner;

public class checkArraySorted {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of elements in the array: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        for(int i=1; i<n; i++) {
            if(arr[i] < arr[i-1]) {
                System.out.println("The array is not sorted.");
                return;
            }
        }
    }
}
