public class exceptio2 {

    public static void main(String[] args) {
        int num1 = 6;
        int num2 = 7;
        int result = 0;
        int No[] = { 1, 2, 4, 6, 8 };
        String name = null;
        try {
            result = num1 / name.length();
            System.out.println(No.length);
            System.out.println(No[5]);

        } catch (ArithmeticException obj) {
            System.out.println("the division can't divide by that zero  number");

        } catch (ArrayIndexOutOfBoundsException obj) {
            System.out.println(No.length - 1);
            System.out.println("Index of array no not found");

        } catch (Exception ob) {
            System.out.println("Something went wrong");

        }
        System.out.println(result);
        System.out.println("code successfully run");
    }

}
