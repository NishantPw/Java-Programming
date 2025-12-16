import java.util.Scanner;

public class Launch1 {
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
        // logic of finding the total number of positive,negative,even,odd
        int positive = 0, negative = 0, even = 0, odd = 0, zeros = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (arr[i][j] > 0) {
                    positive++;
                }
                if (arr[i][j] < 0) {
                    negative++;
                }
                if (arr[i][j] % 2 == 0) {
                    even++;
                }
                if (arr[i][j] % 2 != 0) {
                    odd++;
                }
                if (arr[i][j] == 0) {
                    zeros++;
                }
            }
        }
        System.out.println("Total number of positive element " + positive);
        System.out.println("Total number o negative elementf " + negative);
        System.out.println("Total number of even element " + even);
        System.out.println("Total number of odd element " + odd);
        System.out.println("Total number of zeros element " + zeros);
    }

}
