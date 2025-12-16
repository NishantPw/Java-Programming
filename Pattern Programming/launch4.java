public class launch4 {
    public static void main(String[] args) {

        int n = 8;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (j == 0 || i == 0 && j <= (n - 1) / 2.5 || j == n / 2 && i > 0 && i < 5
                        || j == n / 2 && i > n / 2
                        || i == n - 1 && j <= (n - 3) / 2.5) {
                    System.out.print(" *");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.print(" ");

            for (int j = 0; j < n; j++) {
                if (j == 0 || i == 0 && j <= (n - 1) / 2.5 || j == n / 2 && i > 0 && i < 4
                        || i == n / 2 && j < n / 2.8 || j == n / 2 && i > n / 2
                        || i == n - 1 && j <= (n - 3) / 2.5) {
                    System.out.print(" *");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.print("");

            for (int j = 0; j < n; j++) {
                if (j == 0 || i == 0 && j <= (n - 1) / 2.5 || j == n / 2 && i > 0 && i < 4
                        || i == n / 2 && j < n / 2.8 || j == n / 2 && i > n / 2
                        || i == n - 1 && j <= (n - 3) / 2.5) {
                    System.out.print(" *");
                } else {
                    System.out.print("    ");
                }
            }
            System.out.print("");
            for (int j = 0; j < n; j++) {
                if (j == 0) {
                    System.out.print(" *");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();

        }
    }

}
