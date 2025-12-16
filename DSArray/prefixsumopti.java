import java.util.*;
import java.io.*;

public class prefixsumopti {

    public static void findsummatrix(int arr[][]) {

        int n = arr.length;
        int m = arr[0].length;
        for (int i = 0; i < n; i++) {
            for (int j = 1; j < m; j++) {
                arr[i][j] += arr[i][j - 1];
            }
        }
        for (int j = 0; j < m; j++) {
            for (int i = 1; i < n; i++) {
                arr[i][j] += arr[i - 1][j];
            }
        }

    }

    public static int sumregion(int arr[][], int r1, int c1, int r2, int c2) {
        int sum = 0, up = 0, left = 0, repeated_region = 0, result = 0;
        sum = arr[r2][c2];
        up = arr[r1 - 1][c2];
        left = arr[r2][c1 - 1];
        repeated_region = arr[r1 - 1][c1 - 1];

        result = sum - up - left + repeated_region;
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a no of rows in matrix  ");
        int m = sc.nextInt();
        System.out.println("Enter a no of coloumn in matrix");
        int n = sc.nextInt();
        int arr[][] = new int[m][n];

        System.out.println("enter the element of the matrix");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        int r1, c1, r2, c2;
        System.out.println("Enter number of r1 cordinator");
        r1 = sc.nextInt();
        System.out.println("Enter number of c1 cordinator");
        c1 = sc.nextInt();
        System.out.println("Enter number of r2 cordinator");
        r2 = sc.nextInt();
        System.out.println("Enter number of c2 cordinator");
        c2 = sc.nextInt();

        findsummatrix(arr);
        int result = sumregion(arr, r1, c1, r2, c2);

        System.out.println("Sum of element of given rectangle is " + result);

    }
}
