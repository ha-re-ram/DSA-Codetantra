import java.util.Arrays;
import java.util.Scanner;
// This program calculates the maximum scalar product of two vectors.
// The scalar product is the sum of the products of corresponding elements.
public class maxScalarProductOfTwoVector {
    public static void main(String[] args) {
        try (Scanner scn = new Scanner(System.in)) {
            System.out.print("Enter the size of the vectors: ");
            int n = scn.nextInt();
            int[] vector1 = new int[n];
            int[] vector2 = new int[n];

            System.out.println("Enter the elements of the first vector: ");
            for (int i = 0; i < n; i++) {
                vector1[i] = scn.nextInt();
            }

            System.out.println("Enter the elements of the second vector: ");
            for (int i = 0; i < n; i++) {
                vector2[i] = scn.nextInt();
            }

            Arrays.sort(vector1);
            Arrays.sort(vector2);
            // Calculate the scalar product
            long scalarProduct = 0;
            for (int i = 0; i < n; i++) {
                scalarProduct += (long) vector1[i] * vector2[i];
            }

            System.out.println("The maximum scalar product of the two vectors is: " + scalarProduct);
        }
    }
    
}
