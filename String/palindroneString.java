import java.util.Scanner;

public class palindroneString {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string to check a palindrone or not");
        String original = sc.nextLine();

        String reverse = "";
        String str = "Chetan";

        for (int i = original.length() - 1; i >= 0; i--) {

            reverse = reverse + original.charAt(i);
        }

        if (original.endsWith(reverse)) {
            System.out.println("Gievn String is a palindrone string " + original);
        } else {
            System.out.println("Given string " + original + " is not palindrone string ");
        }
        System.out.println(reverse);

    }
}
