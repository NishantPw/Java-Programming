public class Arith {

    public static void main(String[] args) {
        int a = 20;
        // a = a++;
        a = a++;

        // System.out.println(a);
        System.out.println(a);

        int b = 30;
        int n = 60, m = 60;
        b = b--;
        System.out.println(a);
        System.out.println(b);
        // System.out.println(a + b);
        System.out.println(a - b);
        System.out.println(a / b);
        System.out.println(a * b);
        System.out.println(n + m);
        System.out.println(n < m);
        System.out.println(n == m);
        System.out.println(n > m);
        System.out.println(n != m);
        System.out.println(a < b && a < n);

        System.out.println(a < b && b < n && a < n);
        // System.out.println(a++);
        // System.out.println(+a);

    }
}