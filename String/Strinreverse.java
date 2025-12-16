import java.util.Scanner;

public class Strinreverse {

    public static void main(String[] args) {

        String str = "chetan";
        String reverse = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            char ch = str.charAt(i);
            reverse += ch;

        }
        System.out.println("The string in reverse order is " + reverse);

    }
}
