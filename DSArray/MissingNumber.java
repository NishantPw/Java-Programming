public class MissingNumber {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5, 7, 6 };
        int n = arr.length;
        int sum_natural_num = ((n + 1) * (n + 2)) / 2;
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += arr[i];
        }
        int Missing_element = sum_natural_num - sum;
        System.out.println("Missing number in an array is = " + Missing_element);
    }
}
