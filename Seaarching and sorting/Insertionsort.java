import java.util.*;
import java.io.*;

public class Insertionsort {

    public static void insertionsort(int arr[]) {
        for (int i = 1; i < arr.length; i++) {

            int j = i;
            {
                while (j > 0 && arr[j] < arr[j - 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j - 1];
                    arr[j - 1] = temp;
                    j--;

                }
            }

        }

    }

    public static void main(String[] args) {
        int arr[] = { 20, 10, 9, 64, 76, 3, 2, 1 };
        // function calling
        insertionsort(arr);
        System.out.println("Sorted array is");
        System.out.println(Arrays.toString(arr));

    }
}
