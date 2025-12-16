import java.util.Scanner;

public class Launchnumber {

    public static void Findnumber(int arr[][], int m, int n) {
        // int tab = 0;
        // int m;
        // int n;

        int positivenumber = 0;
        int negativenumber = 0;
        int oddnumber = 0;
        int evennumber = 0;
        int zero = 0;
        // System.out.println(" positive number in a matrix are");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                {
                    int num = arr[i][j];

                    if (num > 0) {
                        positivenumber++;
                    }
                    if (num < 0) {
                        negativenumber++;

                    }
                    if (num == 0) {
                        zero++;
                    }
                    if (num != 0 && num % 2 != 0) {
                        oddnumber++;
                    }
                    if (num != 0 && num % 2 == 0) {
                        evennumber++;
                    }
                }

            }
        }

        System.out.println("Positive number are" + positivenumber);
        System.out.println("Negative number are :" + negativenumber);

        System.out.println("Zero number are: " + zero);
        System.out.println("odd number are :" + oddnumber);

        System.out.println("Even number are :" + evennumber);

    }
    // return tab;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a first row number");
        int n = sc.nextInt();
        System.out.println("Enter a coloumn number M");
        int m = sc.nextInt();
        int arr[][] = new int[m][n];
        System.out.println("Enter num of elementnin matrix");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                arr[i][j] = sc.nextInt();
            }
        }

        Findnumber(arr, n, m);
        // System.out.println(result);

    }
}
