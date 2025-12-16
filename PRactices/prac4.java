public class prac4 {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5, 7, 8 };
        int n = arr.length;
        int sum_natural_num = ((n + 1) * (n + 1 + 1)) / 2;
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += arr[i];
        }

        int miss_value = 0;
        miss_value = sum_natural_num - sum;
        System.out.println(miss_value);
    }
}

public static void rotatematrix(int arr[][]) {
    int m = arr.length;
    int n = arr[0].length;
    for (int i = 0; i < n; i++) {
        for (int j = i; j < n; j++) {
            int temp = arr[i][j];
            arr[i][j] = arr[j][i];
            arr[j][i] = temp;

        }
    }

    for (int i = 0; i < n; i++) {
        int li = 0;
        int ri = n - 1;
        while (li < ri) {
            int temp = arr[i][li];
            arr[i][li] = arr[i][ri];
            arr[i][ri] = temp;
            li++;
            ri--;
        }
    }
}