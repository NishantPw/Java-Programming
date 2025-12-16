
//package Multipleth;
import java.util.*;

class MyThread implements Runnable {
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

public class Launch5 {
    public static void main(String[] args) throws Exception {
        System.out.println("main method start");
        MyThread t1 = new MyThread();
        Thread t = new Thread(t1);
        t1.run();
        System.out.println("Main method ended");
    }
}
