import java.util.Scanner;
public class reverseArray {
    public static void main(String args[]){
        try(Scanner sc= new Scanner(System.in)){
        System.out.print("Enter the size of an Array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the elements of the array:");
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        for(int i = n-1; i>=0; i--){
            System.out.print(arr[i] + " ");
        }
        }
    }
    
}
