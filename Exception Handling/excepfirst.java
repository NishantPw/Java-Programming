/**
 * excepfirst
 */
public class excepfirst {

    public static void main(String[] args) {
        int num1 = 20;
        int num2 = 5;
        int result = 0;
        try {
            result = num1 / num2;
            System.out.println(result);

        } catch (Exception e) {
            System.out.println("something went wrong in above code");
        }
        System.out.println(result);

        System.out.println("Division of two number is:" + " " + result);
    }

}
