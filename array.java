class array {
    public static void main(String[] args) {
        int num[][] = new int[3][3];
        num[0][0] = 5;
        num[0][1] = 3;
        num[0][2] = 2;
        num[1][0] = 6;
        num[1][1] = 7;
        num[1][2] = 8;
        num[2][0] = 9;
        num[2][1] = 13;
        num[2][2] = 15;

        for (int i = 0; i <= 2; i++) {
            for (int j = 0; j <= 2; j++) {
                System.out.print(num[i][j] + " ");
            }

            System.out.println();
        }
    }

}
