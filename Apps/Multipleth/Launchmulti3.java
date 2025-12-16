import java.util.Scanner;

class calc implements Runnable {
    public void run() {
        System.out.println("Calculation task has start");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number");
        int num = sc.nextInt();
        System.out.println("Enter second number");
        int num2 = sc.nextInt();
        int res = num * num2;
        System.out.println(res);
        System.out.println("Calculation task has ended");

    }
}

class message implements Runnable {
    public void run() {
        System.out.println("Important message has started");
        for (int i = 0; i <= 3; i++) {
            System.out.println("It is the message class");
        }
        System.out.println("Important messge has ended");
    }
}

public class Launchmulti3 {
    public static void main(String[] args) {
        System.out.println("main thread");
        calc c = new calc();
        message m = new message();
        Thread t = new Thread(c);
        Thread t1 = new Thread(m);
        t1.run();
        t.run();
    }

}