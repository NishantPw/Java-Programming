import java.util.Scanner;

public class counter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENter the number for count check");
        long n = sc.nextLong();
        long count = 0;
        while (n > 0) {
            long last = n % 10;
            System.out.println(last);
            count = count + 1;
            n = n / 10;
        }
        System.out.println(count);

    }
}
