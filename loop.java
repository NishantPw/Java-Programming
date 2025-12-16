class loop {
    public static void main(String[] args) {
        int num[] = { 5, 6, 7, 8 };
        for (int n : num) {
            System.out.println(n);
        }
        int nums[][] = {
                { 5, 4, 6, 7 },
                { 9, 6, 4, 3 },
                { 0, 1, 3, 6 },
        };
        for (int a[] : nums) {
            for (int b : a) {
                System.out.print(b + "  ");
            }

            System.out.println();
        }
    }

}