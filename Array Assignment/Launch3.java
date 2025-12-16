public class Launch3 {
    public static void main(String[] args) {
        int arr[] = { 10, 9, -7, -4, -6, 8, 9, 6, 7, };
        int nums = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > nums) {
                nums = arr[i];
            }

        }
        System.out.println("max element in array " + nums);

    }
}
