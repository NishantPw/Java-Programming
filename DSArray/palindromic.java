public class palindromic {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 3, 2, 1 };
        int n = arr.length;
        int flag = 0;
        for (int i = 0; i < n / 2; i++) {
            if (arr[i] != arr[n - i - 1]) {
                System.out.println("it is not palindromic array");
                flag = 1;
                break;
            }
        }
        if (flag == 0) {
            System.out.println("It is palindromic array");
        }
    }
}
