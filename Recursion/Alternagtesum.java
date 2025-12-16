import java.util.Scanner;

public class Alternagtesum {
    public static int Alternagtesum(int n) {
        // int result = 0;
        if (n == 0) {
            return n;
        }
        if (n % 2 == 0) {
            return Alternagtesum(n - 1) - n;
        } else {
            return Alternagtesum(n - 1) + n;
        }
    }

    public static void main(String[] args) {
        // Driver code
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to find alternate sum");
        int n = sc.nextInt();
        int result = Alternagtesum(n);
        System.out.println("Alternae sum of the number is" + result);
    }
}