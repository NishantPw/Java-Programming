import java.util.Scanner;

public class Launchdiagonal2 {

    public static void diagonalelment(int arr[][], int n, int m) {
        m = arr.length;
        n = arr[0].length;
        int result = 0;
        System.out.println("Element of the above secondary diagonal are:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j || i + j == m - 1) {
                    System.out.print(arr[i][j] + "  ");
                }
                //
            }
        }

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no of row ");
        int n = sc.nextInt();
        System.out.println("Enter a no of coloumn");
        int m = sc.nextInt();

        int arr[][] = new int[m][n];
        System.out.println("Enter a elements in matrix form");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();

            }
        }
        diagonalelment(arr, n, m);
    }
}
