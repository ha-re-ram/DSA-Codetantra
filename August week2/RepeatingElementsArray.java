import java.util.Scanner;

public class RepeatingElementsArray {
    public static void main(String[] args) {
        try (Scanner scn = new Scanner(System.in)) {
            System.out.print("Enter the size of the array: ");
            int n = scn.nextInt();
            int[] arr = new int[n];
            boolean[] visited = new boolean[n]; // to mark checked elements
            
            System.out.println("Enter the elements of the array: ");
            for (int i = 0; i < n; i++) {
                arr[i] = scn.nextInt();
            }
            
            System.out.println("Repeating elements are:");
            boolean found = false;
            for (int i = 0; i < n; i++) {
                if (visited[i]) continue;
                int count = 1;
                for (int j = i + 1; j < n; j++) {
                    if (arr[i] == arr[j]) {
                        count++;
                        visited[j] = true;
                    }
                }
                if (count > 1) {
                    System.out.println(arr[i]);
                    found = true;
                }
            }
            
            if (!found) {
                System.out.println("No repeating elements found.");
            }
        }
    }
}
