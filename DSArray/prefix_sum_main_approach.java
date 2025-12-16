import java.util.Scanner;
import java.io.*;

public class prefix_sum_main_approach {
    public static void prefixSumMatrix(int arr[][]) {
        int m = arr.length;
        int n = arr[0].length;
        // Traverse the array in row wise
        for (int i = 0; i < m; i++) {
            for (int j = 1; j < n; j++) {
                arr[i][j] += arr[i][j - 1];

            }
        }
        // Traverse the array in column wise
        for (int j = 0; j < n; j++) {
            for (int i = 1; i < m; i++) {
                arr[i][j] += arr[i - 1][j];
            }
        }
    }

    public static int sumregion(int arr[][], int r1, int c1, int r2, int c2) {
        int sum = 0, up = 0, lf = 0, repeated_region = 0;
        sum = arr[r2][c2];
        up = arr[r1 - 1][c2];
        lf = arr[r2][c1 - 1];
        repeated_region = arr[r1 - 1][c1 - 1];
        int result = sum - up - lf + repeated_region;
        return result;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number in row of matrix");
        int m = sc.nextInt();
        System.out.println("Enter number in column of matrix");
        int n = sc.nextInt();
        int arr[][] = new int[m][n];
        System.out.println("Enter number in matrix");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        int r1, c1, r2, c2;
        System.out.println("Enetr the r1 cordinators");
        r1 = sc.nextInt();
        System.out.println("Enter number of c1 cordinator");
        c1 = sc.nextInt();
        System.out.println("Enter number of r2 cordinator");
        r2 = sc.nextInt();
        System.out.println("Enter number of c2 cordinator");
        c2 = sc.nextInt();

        prefixSumMatrix(arr);
        int result = sumregion(arr, r1, c1, r2, c2);

        System.out.println("Sum of element of given rectangle is " + result);
    }
}