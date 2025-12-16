public class Even_number {
    public static int evennum(int[] arr) {
        int result = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 1) {
                result += arr[i];
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int arr[] = { 3, 20, 4, 6, 9 };

        int result = evennum(arr);
        System.out.println(result);
    }
}
