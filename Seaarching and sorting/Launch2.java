
import java.util.Scanner;

public class Launch2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the element size in the array");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the element in the array");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the target element ");
        int x = sc.nextInt();

        int res = -1;
        for (int i = arr.length; i >= 0; i--) {

            if (arr[i] == x) {
                res = i;

            }
        }

        if (res == -1) {
            System.out.println("THe element is not present i location");

        } else {
            System.out.println("element present at locatio  " + res);
        }
    }
}
