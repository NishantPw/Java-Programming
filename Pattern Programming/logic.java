public class logic {
    public static void main(String[] args) {
        int n = 30;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) {

                    System.out.print(i++);
                    System.out.println(" " + j++);
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

}
