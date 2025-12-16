import java.util.*;

public class Stringpalindrone {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the string to check is palindrone or not");
        String str = sc.nextLine();
        String original = str.toLowerCase();

        String reverse = new StringBuilder(original).reverse().toString();

        if (original.equals(reverse)) {
            System.out.println("Given string is palindrone string");
        } else {
            System.out.println("Given String is not palindrone String");
        }
    }
}
