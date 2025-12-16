class contrac {
    public static void main(String[] args) {
        /*
         * String s1 = "pwjava";
         * String s2 = "skill";
         * String s3 = s1.concat(s2);
         * String s4 = new String("pwjava");
         * String s5 = s1.concat(s4);
         * 
         * System.out.println(s1);
         * System.out.println(s2);
         * System.out.println(s3);
         * System.out.println(s4);
         * System.out.println(s5);
         */
        String s1 = "pwjava";
        String s2 = "skill";
        String s3 = s1 + s2;
        String s4 = new String("pwjava");
        String s5 = s1 + s4;

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);
    }
}