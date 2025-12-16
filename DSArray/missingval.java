public class missingval {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 4, 7, 3, 6 };
        int n = arr.length;
        // formula of sum of natural number
        int sum_natural_num = ((n + 1) * (n + 2)) / 2;
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += arr[i];
        }
        int missing_elem = sum_natural_num - sum;

        System.out.println("missing number is :" + missing_elem);

    }
}
