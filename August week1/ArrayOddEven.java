import java.util.Scanner;
public class ArrayOddEven {
    public static void main(String[] args) {
        try(Scanner scn = new Scanner(System.in)){
            System.out.print("Enter the size of an Array: ");
            int n=scn.nextInt();
            int arr[] = new int[n];
            System.out.println("Enter the elements of the array: ");
            // Input the elements of the array and count odd and even numbers
            int odd =0, even = 0;
            for(int i = 0; i<n; i++){
                arr[i] = scn.nextInt();
                if(arr[i] % 2 == 0){
                    even++;
                } else {
                    odd++;
                }
            }
            System.out.println("Number of even elements: " + even);
            System.out.println("Number of odd elements: " + odd);

        }
    }
}
