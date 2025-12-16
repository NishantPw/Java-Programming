import java.util.Scanner;

public class Prefix_sum {
    public static int Prefixsum(int arr[][], int r1, int c1, int r2, int c2) {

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
        int n = sc.nextInt();
        System.out.println("Enter the no of coloumn in matrix");
        int m = sc.nextInt();

        int arr[][] = new int[n][m];
        System.out.println("Enter the element in an arrays");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        int r1, c1, r2, c2;
        System.out.println("Enter the r1 cordinator element");
        r1 = sc.nextInt();
        System.out.println("Enter the c1 cordinator element");
        c1 = sc.nextInt();
        System.out.println("Enter the r2 cordinator element");
        r2 = sc.nextInt();

        System.out.println("Enter the c2 cordinator element");
        c2 = sc.nextInt();

        int result = Prefixsum(arr, r1, c1, r2, c2);
        System.out.println("Prefix sum of the matrix is " + result);

    }
}
