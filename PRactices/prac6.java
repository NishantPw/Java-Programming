public class prac6 {
    public static void main(String[] args) {

        int sum = 0;
        int arr[][] = { { 1, 1, 1, 1 },
                { 1, 1, 1, 1 },
                { 1, 1, 1, 1 },
                { 1, 1, 1, 1 } };
        int r1 = 0;
        int r2 = 3;
        int c1 = 0;
        int c2 = 3;
        for (int i = r1; i <= r2; i++) {
            for (int j = c1; j <= c2; j++) {
                sum += arr[i][j];
            }

        }
        System.out.println(sum);
    }
}
