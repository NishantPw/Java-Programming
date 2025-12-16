public class praceven {
    public static void main(String[] args) {
        int arr[] = { 10, 7, -5, 8, 9, 0, -4, 12 };
        int result;
        int max = 0;
        for (int i = 0; i < arr.length; i++) {
            max = Math.max(max, arr[i]);
            // max = arr[i];

        }
        System.out.println(max);
    }
}
