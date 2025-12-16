public class Missingnumr {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5, 7, 8 };
        int n = arr.length;

        int sum_of_natural_no = ((n + 1) * (n + 2)) / 2;
        int sum_of_element = 0;
        for (int i = 0; i < n; i++) {
            sum_of_element += arr[i];
        }
        int Missing_Number = sum_of_natural_no - sum_of_element;
        System.out.println("The missing element in an array is " + Missing_Number);
        // System.out.println("The missing element in an array is " +
        // sum_of_natural_no);
        // System.out.println("The missing element in an array is " + sum_of_element);

    }
}
