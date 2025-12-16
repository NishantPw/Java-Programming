import java.util.*;

public class SecondaryDiagonal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("ENter the no of row in array");
        int n = sc.nextInt();
        System.out.println("Enter the number of coloumn in array");
        int m = sc.nextInt();

        int arr[][] = new int[n][m];
        System.out.println("Enter no of element to present in array");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (i + j < n - 1) {
                    System.out.println(arr[i][j]);
                }
            }
        }
    }
}
