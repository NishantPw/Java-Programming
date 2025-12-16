public class binarySearchin {
    public static int binarySearchin(int arr[], int low, int high, int x) {
        int result = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == x) {
                return mid;
            } else if (arr[mid] < x) {
                return binarySearchin(arr, mid + 1, high, x);
            } else {
                return binarySearchin(arr, low, mid - 1, x);
            }

        }
        return result;
    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 25 };
        int low = 0;
        int high = arr.length - 1;
        int x = 1;
        int result = binarySearchin(arr, low, high, x);
        System.out.println("The target element is located in array at position  " + result);
    }
}
