public class minmax {

    public static int findSecondLargest(int[] arr) {
        // Initialize the first and second largest values
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        // Traverse the array to find the largest and second largest elements
        for (int num : arr) {
            if (num > first) {
                second = first; // Update second to the old largest
                first = num; // Update largest to the current number
            } else if (num > second && num != first) {
                second = num; // Update second largest
            }
        }

        // If there is no valid second largest, return -1 or any other indication
        return (second == Integer.MIN_VALUE) ? -1 : second;
    }

    public static void main(String[] args) {
        // Test array
        int[] arr = { 34, 21, 54, 65, 43 };

        // Find and print the second largest element
        int result = findSecondLargest(arr);
        if (result == -1) {
            System.out.println("There is no second largest element.");
        } else {
            System.out.println("The second largest element is: " + result);
        }
    }
}
