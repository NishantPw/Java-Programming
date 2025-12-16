public class powerBrute {

    public static int powernum(int a, int b) {
        int result;

        if (b == 1) {
            return a;
        } else {
            result = a * powernum(a, b - 1);
            return result;
        }
    }

    public static void main(String[] args) {
        int a = 2;
        int b = 4;
        int result = powernum(a, b);
        System.out.println("The power of number a^b is" + result);
    }
}
