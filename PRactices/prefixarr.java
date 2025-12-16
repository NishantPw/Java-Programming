public class prefixarr {
    public static void main(String[] args) {
        int arr[] = { 2, 4, 6, 8, 10 };
        int n = arr.length;
        int sum = 0;
        for (int i = 1; i < n; i++) {
            arr[i] = arr[i] + arr[i - 1];
            sum = arr[i];

        }
        System.out.println(sum);

    }
}
