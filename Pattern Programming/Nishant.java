public class Nishant {
    public static void main(String[] args) {
        int n = 10;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (j == 0 || i == j || j == n - 1) {
                    System.out.print(" *");
                } else {
                    System.out.print(" ");

                }

            }
            System.out.print("");
            for (int j = 0; j < n; j++) {
                if (i == 0 && j > 2 || j == (n - 1) / 2 || i == n - 1 && j > 2) {
                    System.out.print("*");

                } else {

                    System.out.print("  ");
                }

            }
            System.out.print("");
            for (int j = 0; j < n; j++) {
                if (i == 0 && j > 6 && j < 10 || j == 0 && i < 4 || i == 4 && j > 1 && j < 5 || j == 7 && i > 4
                        || i == n - 1 && j > 5) {
                    System.out.print(" *");

                } else {

                    System.out.print(" ");
                }

            }
            System.out.print(" ");
            for (int j = 0; j < n; j++) {
                if (j == 0 || i == (n - 1) / 2 && j < 5 || j == 9) {
                    System.out.print(" *");

                } else {

                    System.out.print(" ");
                }

            }
            System.out.print("  ");
            for (int j = 0; j < n; j++) {
                // System.out.print(" ");

                if (i == 0 && j > 3 && j < 10 || j == 2 || j == 5 || i == (n - 1) / 2 && j < 8) {
                    System.out.print("*");
                } else {
                    System.out.print("   ");
                }
            }

            System.out.print("");
            for (int j = 0; j < n; j++) {
                if (j == 0 || i == j || j == n - 1) {
                    System.out.print(" *");
                } else {
                    System.out.print(" ");

                }

            }
            System.out.print("                          ");
            for (int j = 0; j < n; j++) {
                if (i == 0 || j == 3) {
                    System.out.print(" " + " *");
                } else {
                    System.out.print("");

                }

            }
            System.out.println();
        }
    }
}
