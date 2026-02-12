import java.util.Scanner;
public class subsetCheck {
    public static void main(String[] args) {
       try (Scanner scn = new Scanner(System.in)) {
            System.out.print("Enter the size of the first array: ");
            int n1 = scn.nextInt();
            int[] arr1 = new int[n1];
            System.out.println("Enter the elements of the first array: ");
            for (int i = 0; i < n1; i++) {
                arr1[i] = scn.nextInt();
            }

            System.out.print("Enter the size of the second array: ");
            int n2 = scn.nextInt();
            int[] arr2 = new int[n2];
            System.out.println("Enter the elements of the second array: ");
            for (int i = 0; i < n2; i++) {
                arr2[i] = scn.nextInt();
            }

            boolean isSubset = true;
            for (int i = 0; i < n2; i++) {
                boolean found = false;
                for (int j = 0; j < n1; j++) {
                    if (arr2[i] == arr1[j]) {
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    isSubset = false;
                    break;
                }
            }

            if (isSubset) {
                System.out.println("The second array is a subset of the first array.");
            } else {
                System.out.println("The second array is not a subset of the first array.");
            }
        } 
    }
}
