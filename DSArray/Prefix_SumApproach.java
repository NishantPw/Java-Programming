import java.util.Scanner;
import java.io.*;

//It is brute force apporach that increase time complexity on higher matrix
public class Prefix_SumApproach {
    public static int Prefix_SumApproach(int arr[][], int r1, int c1, int r2, int c2) {
        int sum = 0;
        for (int i = r1; i <= r2; i++) {
            for (int j = c1; j <= c2; j++) {
                sum += arr[i][j];
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no of row in matrix");
        int m = sc.nextInt();
        System.out.println("Enter no of coloum in matrix");
        int n = sc.nextInt();
        int arr[][] = new int[m][n];
        System.out.println("Enter no in matrix");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();

            }
        }
        int r1, c1, r2, c2;
        System.out.println("Enter num of r1 cordinator");
        r1 = sc.nextInt();
        System.out.println("Enter num of c1 cordinator");
        c1 = sc.nextInt();
        System.out.println("Enter num of r2 cordinator");
        r2 = sc.nextInt();
        System.out.println("Enter num of c2 cordinator");
        c2 = sc.nextInt();

        int result = Prefix_SumApproach(arr, r1, c1, r2, c2);
        System.out.println("Sum of the prefix in 2D matrix are " + result);
    }

}
