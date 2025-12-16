import java.util.Arrays;

public class Selectionsort {
    public static void selectionsort(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            int min_idx = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[min_idx]) {
                    min_idx = j;
                }

            }
            if (min_idx != i) {
                int temp = arr[min_idx];
                arr[min_idx] = arr[i];
                arr[i] = temp;
            }
        }
    }

    public static void main(String[] args) {
        int arr[] = { 20, 50, 60, 70, 15, 13, 2, 25, 11 };
        selectionsort(arr);
        System.out.println("sorted array is");
        System.out.println(Arrays.toString(arr));

    }
}
