import java.util.Scanner;

public class Launch3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enetr the  number of row");
        int m = sc.nextInt();
        System.out.println("Enter the number of column");
        int n = sc.nextInt();

        int arr[][] = new int[m][n];
        System.out.println("Enter the array element ");

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        // for (int i = 0; i < m; i++) {
        // for (int j = 0; j < n; j++) {
        // if (i == j || i + j == n - 1) {
        // System.out.println(arr[i][j]);
        // }
        // }
        // Optimized apporach
        for (int i = 0; i < m; i++) {

            System.out.println(arr[i][i]);

            if (i != m - 1 - i) {
                System.out.println(arr[i][m - 1 - i]);
            }
        }
    }
}
