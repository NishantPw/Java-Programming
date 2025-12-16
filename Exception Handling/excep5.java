class MyException extends Exception {
    public MyException() {
    }

    public MyException(String set) {
        super(set);
    }
}

public class excep5 {

    public static void main(String[] args) {
        int num1 = 6;
        int num2 = -3;
        try {
            if (num2 < 0) {
                Exception e = new MyException("Number is negative");
                throw e;
                // System.out.print("Enter valisd number");

            } else {
                int result = num1 / num2;
                System.out.print(result);
            }
        } catch (Exception e) {
            System.out.print("Enter valisd number" + e);
        }

    }
}
