import java.util.Scanner;

public class frequencyElementArray {
    public static void main(String[] args) {
        try (Scanner scn = new Scanner(System.in)) {
            System.out.print("Enter the size of the array: ");
            int n = scn.nextInt();
            int[] arr = new int[n];
            boolean[] visited = new boolean[n]; // to mark counted elements
            
            System.out.println("Enter the elements of the array: ");
            for (int i = 0; i < n; i++) {
                arr[i] = scn.nextInt();
            }
            
            System.out.println("Element frequencies:");
            for (int i = 0; i < n; i++) {
                if (visited[i]) {
                    continue; // skip already counted element
                }
                int count = 1;
                for (int j = i + 1; j < n; j++) {
                    if (arr[i] == arr[j]) {
                        count++;
                        visited[j] = true; // mark as counted
                    }
                }
                System.out.println("Element " + arr[i] + ": " + count + " times");
            }
        }
    }
}
