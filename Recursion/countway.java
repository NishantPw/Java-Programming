import java.util.Scanner;

public class countway {
    public static int countStairs(int n) {
        int result = 0;
        if (n <= 1) {
            return n;
        } else {
            return countStairs(n - 1) + countStairs(n - 2);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of n");
        int n = sc.nextInt();

        int result = countStairs(n + 1);
        System.out.println("The number of possible stairs are " + result);
    }
}