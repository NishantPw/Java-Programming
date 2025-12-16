public class printmultiple {
    public static void printmult(int n, int k) {
        // Base case
        if (k == 1) {
            System.out.println(n);
            return;

        }
        printmult(n, k - 1);
        System.out.println(n * k);
    }

    public static void main(String[] args) {
        int n = 25;
        int k = 10;
        printmult(n, k);
        System.out.println();
    }
}