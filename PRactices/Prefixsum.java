import java.util.Scanner;

public class Prefixsum {
    public static int prefixSum(int arr[][], int r1, int c1, int r2, int c2) {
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
        System.out.println("Enter no of row in matrix");
        int n = sc.nextInt();
        System.out.println("Enter no of coloumn in matrix");
        int m = sc.nextInt();
        int arr[][] = new int[n][m];

        System.out.println("Enter element in matrix");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = sc.nextInt();

            }
        }
        // int r1 = 0, c1 = 0, r2 = 0, c2 = 0;

        System.out.println("Enter the r1 element starts from matrix");
        int r1 = sc.nextInt();
        System.out.println("Enter the c1 element starts from matrix");
        int c1 = sc.nextInt();

        System.out.println("Enter the r2 element starts from matrix");
        int r2 = sc.nextInt();

        System.out.println("Enter the c2 element starts from matrix");
        int c2 = sc.nextInt();

        int result = prefixSum(arr, r1, c1, r2, c2);
        System.out.println("The sum of the matrix is " + result);
    }
}
