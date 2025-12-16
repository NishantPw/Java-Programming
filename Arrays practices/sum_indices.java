public class sum_indices {
    public static int sum_elem(int arr[]) {
        int total = 0;
        for (int i = 1; i < arr.length; i += 2) {
            total += arr[i];
        }
        return total;
    }

    public static void main(String[] args) {
        int arr[] = { 3, 20, 4, 6, 9 };
        int result = sum_elem(arr);
        System.out.println(result);
    }
}