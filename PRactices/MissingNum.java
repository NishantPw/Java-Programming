public class MissingNum {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 6, 8, 7 };
        int n = arr.length;
        int Sum_of_naturalnu = ((n + 1) * (n + 2)) / 2;
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += arr[i];
        }
        int missnumber = Sum_of_naturalnu - sum;
        System.out.println(missnumber);
        System.out.println(sum);
        System.out.println(Sum_of_naturalnu);
        System.out.println(n);

    }
}
