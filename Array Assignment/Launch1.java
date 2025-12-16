class Launch1 {
    public static void main(String[] args) {
        int arr[] = { 3, 20, 4, 6, 9 };
        int n = arr.length;
        int sum = 0, i = 0;

        while (i <= n) {
            sum += arr[i];
            i += 2;
        }
        System.out.println("The sum of the even indices is " + sum);
    }
}
