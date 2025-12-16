public class Arrayreverse {

    public static void main(String[] args) {
        int array[] = { 11, 23, 44, 56, 78, 88, 89, 96, 98 };
        int n = array.length;
        for (int i = 0; i < n / 2; i++) {
            int temp = array[i];
            array[i] = array[n - i - 1];
            array[n - i - 1] = temp;

        }
        System.out.println("Reverse of a array");
        for (int i = 0; i < n; i++) {
            System.out.print(array[i] + " ");
        }
    }
}