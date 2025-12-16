public class Launch5 {
    public static void main(String[] args) {
        int arr[] = { 10, 9, -7, -4, -6, 8, 9, 6, 7, };
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        for (int nums : arr) {
            max1 = Integer.max(max1, nums);

        }
        for (int nums : arr) {
            if (nums != max1) {
                max2 = Integer.max(max2, nums);
            }
        }
        if (max2 == Integer.MIN_VALUE) {
            System.out.println("No second largest elemnt in an array");
        }
        System.out.println("The 2nd Largest elemnt in an array is " + max2);
    }
}
