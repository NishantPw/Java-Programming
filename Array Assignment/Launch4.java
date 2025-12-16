public class Launch4 {
    public static void main(String[] args) {
        int arr[] = { 10, 9, -7, -4, -6, 8, 9, 6, 7 };
        int max = Integer.MIN_VALUE;
        for (int num : arr) {
            max = Math.max(max, num);
        }
        System.out.println("The maxium element iun array is " + max);
    }
}
