public class Duplicate {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5, 8, 6, 3, 2, 1, 5, 4, 4 };
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] == arr[j]) {
                    System.out.println("The Duplicate element in an array is " + arr[i]);
                }
            }
        }
    }
}
