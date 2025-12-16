class prac {
    public static void main(String[] args) {

        int arr[] = { 1, 2, 3, 4, 3, 2, 1, 5 };
        int n = arr.length;
        int flag = 0;
        for (int i = 0; i < n / 2; i++) {
            if (arr[i] != arr[n - i - 1]) {
                flag = 1;
                break;
            }
        }
        if (flag == 1) {
            System.out.println("It is not palindronic array");
        } else {
            System.out.println("It is palindrone array");
        }
    }
}