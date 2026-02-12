import java.util.Arrays;
import java.util.Scanner;
// This program finds the second Largest element in an array.
public class secondSmallestInArray {
    public static void main(String[] args){
        try (Scanner scn = new Scanner(System.in)){
            System.out.print("Enter the size of the array: ");
            int n = scn.nextInt();
            int arr[] = new int[n];
            System.out.println("Enter the elements of the array: ");
            for (int i = 0; i < n; i++) {
                arr[i] = scn.nextInt();
            }
            Arrays.sort(arr);
            // int largest = -1, secondLargest = -1;
            // for (int i = 0; i < n; i++) {
            //     if (arr[i] > largest) {
            //         secondLargest = largest;
            //         largest = arr[i];
            //     } else if (arr[i] > secondLargest && arr[i] < largest) {
            //         secondLargest = arr[i];
            //     }
            // }
            // if (secondLargest == -1) {
            //     System.out.println("There is no second Largest element in the array.");
            // } else {
            //     System.out.println("The second Largest element in the array is: " + secondLargest);
            // }
            int secondSmallest = -1, smallest = arr[0];
            for (int i = 1; i < n; i++) {
                if (arr[i] < smallest) {
                    secondSmallest = smallest;
                    smallest = arr[i];
                } else if (arr[i] > smallest && (secondSmallest == -1 || arr[i] < secondSmallest)) {
                    secondSmallest = arr[i];
                }
            }
            if (secondSmallest == -1) {
                System.out.println("There is no second smallest element in the array.");
            } else {
                System.out.println("The second smallest element in the array is: " + secondSmallest);
            }

        }
    }
}
