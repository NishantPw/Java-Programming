public class ndMax {
    public static void main(String[] args) {
        int arr[] = { 34, 21, 54, 65, 43 };
        int max1 = 0;
        int max2 = 0;

        for (int val : arr) {
            max1 = Math.max(max1, val);

        }
        System.out.println("The Largest element in array is " + max1);

        for (int val : arr) {
            if (val != max1) {
                max2 = Math.max(max2, val);
            }
        }
        System.out.println("The Second largest element in array is " + max2);
    }
}
