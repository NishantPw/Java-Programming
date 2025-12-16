import java.util.Scanner;

public class findingsquare {
    public static int squareroot(int n) {
        int low = 0, high = n, result = -1;
        while (low <= high) {
            int mid = (low + high) / 2;
            long val = mid * mid;
            if (val == n) {
                return mid;
            } else if (val < n) {
                result = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the square number to find squareroot");
        int n = sc.nextInt();
        int result = squareroot(n);
        System.out.println("The Squareroot of the square numbe is " + result);
    }
}