public class Launch6 {
    public static void main(String[] args) {
        int[] arr = { 1, 3, 7, 9, 4, 5, 6, 8, 5 };
        int n = arr.length;
        for (int i = 1; i <= n; i++) {
            if (arr[i - 1] < arr[i] && arr[i] > arr[i + 1]) {
                System.out.println(arr[i]);
                break;
            }
        }
    }
}
