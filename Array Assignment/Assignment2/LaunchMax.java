import java.util.Scanner;

public class LaunchMax {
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
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                max = Math.max(max, arr[i][j]);

            }
        }
        System.out.println("The max eleent in 2D array is " + max);
    }
}
