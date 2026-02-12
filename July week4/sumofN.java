import java.util.*;
public class sumofN{
    public static void main(String[] args){
        Scanner scn = new Scanner(System.in);
        int n= scn.nextInt(); 
        
        //brute force approach
        // int sum =0;
        // for(int i=1; i<=n; i++){
        //     sum += i;
        // }
        // System.out.println(sum);
        
        
        
        // direct approach
        int sum = n * (n + 1) /2;
        System.out.println(sum);


        
    }
}