import java.util.Scanner;
// This program checks if two arrays are disjoint (i.e., they have no elements in common).
public class ArrayDisjoint {
    public static void main(String[] args) {
        try (Scanner scn = new Scanner(System.in)) {
            System.out.print("Enter the size of the first array: ");
            int n1 = scn.nextInt();
            int arr1[] = new int[n1];
            System.out.println("Enter the elements of the first array: ");
            for (int i = 0; i < n1; i++) {
                arr1[i] = scn.nextInt();
            }

            System.out.print("Enter the size of the second array: ");
            int n2 = scn.nextInt();
            int arr2[] = new int[n2];
            System.out.println("Enter the elements of the second array: ");
            for (int i = 0; i < n2; i++) {
                arr2[i] = scn.nextInt();
            }

            for (int i = 0; i < n1; i++) {
                for (int j = 0; j < n2; j++) {
                    if (arr1[i] == arr2[j]) {
                        System.out.println("The two arrays are not disjoint.");
                        return;
                    }
                }
            }
            System.out.println("The two arrays are disjoint.");
        }
    }
}

