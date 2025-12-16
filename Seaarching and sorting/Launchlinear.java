import java.util.Scanner;

public class Launchlinear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no of elemnt in an array");
        int n = sc.nextInt();
        System.out.println("Enter element in an array");
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter a target elemnt of array");
        int x = sc.nextInt();
        int mx = -1;
        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (arr[i] == x) {
                mx = i;
                break;

            }

        }
        if (mx == -1) {
            System.out.println("Elemnt that not present in an array");
        } else {
            System.out.println("the element found at the position " + mx);
        }
    }
}