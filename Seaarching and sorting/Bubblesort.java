import java.util.Arrays;
import java.util.Scanner;

public class Bubblesort {
    public static void bubblesort(int arr[]) {

        for (int i = 0; i < arr.length; i++) {
            boolean swap = false;
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swap = true;
                }
            }
            if (!swap) {
                break;
            }
        }

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int arr[] = { 2, 5, 6, 4, 8, 3, 1 };
        bubblesort(arr);

        System.out.println(Arrays.toString(arr));
    }
}