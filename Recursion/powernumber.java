import java.util.Scanner;

public class powernumber {
    public static int powerfind(int a, int b) {
        int mid = 0;
        int result = 0;
        int finalresult = 0;
        if (b == 1) {
            return a;
        } else {
            mid = b / 2;
            result = powerfind(a, mid);
            finalresult = result * result;
            if (b % 2 == 0) {
                return finalresult;
            } else {
                return 2 * finalresult;
            }

        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value of a");
        int a = sc.nextInt();
        System.out.println("Enter the value of b");
        int b = sc.nextInt();

        int result = powerfind(a, b);
        System.out.println("The result of a to the power b is " + a + "^" + b + "=" + result);
    }
}