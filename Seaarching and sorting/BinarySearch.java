import java.util.Scanner;

public class BinarySearch {

    public static int binarySearch(int arr[], int x) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] == x) {
                return mid;
            }

            else if (arr[mid] < x) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number in array");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter element in array");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter a target element oin array");
        int x = sc.nextInt();

        int result = binarySearch(arr, x);

        if (result == 0) {
            System.out.println("The element is not present in array");
        } else {
            System.out.println("Element present in array at locaton :" + result);
        }

    }
}
