import java.util.*;
public class halfDiamondPattern {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int totalRows = 2 * n - 1;
        for (int i = 1; i <= totalRows; i++) {
            int num;
            if (i <= n) {
                num = i;
            } else {
                num = totalRows - i + 1;
            }
            for (int j = 1; j <= num; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}
