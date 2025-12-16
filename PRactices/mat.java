import java.util.*;
import java.io.*;

public class mat {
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
        int postive = 0, Negative = 0, Even = 0, Odd = 0, Zero = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (arr[i][j] > 0)
                    postive++;
                if (arr[i][j] < 0)
                    Negative++;
                if ((arr[i][j] % 2 == 0))
                    Even++;
                if (arr[i][j] % 2 == 1)
                    Odd++;
                if (arr[i][j] == 0)
                    Zero++;

            }
        }
        System.out.println("The positive number in array is " + postive);
        System.out.println("The negative number in array is " + Negative);
        System.out.println("The Even number in array is " + Even);
        System.out.println("The odd number in array is " + Odd);
        System.out.println("The Zero number in array is " + Zero);

    }
}
