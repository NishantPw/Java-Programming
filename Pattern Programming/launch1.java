public class launch1 {

    public static void main(String[] args) {
        int n = 10;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 1 || j == 0 || i == (n - 1) / 2 || j == n - 1) {
                    System.out.print(" *");
                } else {
                    System.out.print(" ");
                }
                if (i == 1 || j == 0 || j == (n - 1) / 2 || i == j || j == n - 1 || j == i -
                        1) {
                    System.out.print(" *");
                } else {
                    System.out.print(" ");
                    if (i == 0 || j == 1 && i < (n - 1) / 2) {
                        System.out.print(" *");
                    } else {
                        System.out.print("  ");
                    }
                }
            }
            System.out.println(" ");
            System.out.println("   ");
        }

    }
}
