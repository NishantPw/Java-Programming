import java.util.Scanner;

public class firstoptimize {
    public static int firstoptimize(int arr[], int x) {
        int low = 0;
        int high = arr.length - 1;
        int result = 0;

        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] == x) {
                result = mid;
                high = mid - 1;
            } else if (arr[mid] < x) {
                low = mid + 1;

            } else {
                high = mid - 1;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no of element in  array");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter elemnt in an array");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter target elemnt in arr");
        int x = sc.nextInt();

        int result = firstoptimize(arr, x);
        if (result == 0) {
            System.out.println("Elemnt not present in an arrray");
        } else {
            System.out.println("Elemnt present in array at position " + result);
        }
    }
}