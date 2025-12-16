import java.util.Scanner;

public class excep3 {
    public static void main(String[] args) {
        int num = 0;
        // Scanner sc = new Scanner(System.in);
        try (Scanner sc = new Scanner(System.in);) {
            num = sc.nextInt();
            // sc.close();
        }
        //
        System.out.println(num);
    }

}
