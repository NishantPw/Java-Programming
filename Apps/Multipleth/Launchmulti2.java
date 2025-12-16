
class MyThread extends Thread {
    public void run() {
        System.out.println("child thread");
    }
}

public class Launchmulti2 {
    public static void main(String[] args) {
        System.out.println("main Thread");
        MyThread t = new MyThread();
        t.start();

    }
}