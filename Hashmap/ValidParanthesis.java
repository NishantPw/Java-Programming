import java.util.Scanner;
import java.util.Stack;

public class ValidParanthesis {
    public static boolean isValid(String str) {
        char[] chars = str.toCharArray();

        Stack<Character> stack1 = new Stack<>();

        for (char ele : chars) {
            if (ele == '(' || ele == '[' || ele == '{') {
                stack1.push(ele);
                continue;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string in stack");
        String str = sc.nextLine();
        System.out.println("It is valid parenthesis " + isValid(str));
    }
}
