public class Binarysearch {
    public static int binarysearch(int arr[], int low, int high, int x) {

        int result = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == x) {
                return mid;
            } else if (arr[mid] < x) {
                return binarysearch(arr, mid + 1, high, x);
            } else {
                return binarysearch(arr, low, mid - 1, x);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int arr[] = { 2, 3, 5, 7, 8, 10, 12, 14 };
        int low = 0;
        int high = arr.length - 1;
        int x = 2;
        int result = binarysearch(arr, low, high, x);
        System.out.println("The position of the elment in array " + result);
    }
}