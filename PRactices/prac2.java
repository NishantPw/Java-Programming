public class prac2 {
    public static void main(String[] args) {
        int arr[] = { 0, 1, 2, 3, 4, 5, 6, 7, 8, 9 };
        int n = arr.length;
        for (int i = 0; i < n / 2; i++) {

            int temp = arr[i];
            arr[i] = arr[n - 1 - i];
            arr[n - 1 - i] = temp;

        }
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }

    }
}
