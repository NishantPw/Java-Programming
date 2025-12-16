//
class Library implements Runnable {
    String res1 = new String("JAVA");
    String res2 = new String("SQL");
    String res3 = new String("DSA");

    public void run() {
        String name = Thread.currentThread().getName();
        if (name.equals("student1")) {
            try {
                Thread.sleep(1000);
                synchronized (res1) {
                    System.out.println("Student1 has acc" + res1);
                    Thread.sleep(1000);
                    synchronized (res2) {
                        System.out.println("student1 has acc" + res2);
                        Thread.sleep(1000);
                        synchronized (res3) {
                            System.out.println("student2 has acc" + res3);
                        }

                    }

                }
            } catch (Exception e) {
                System.out.println("some problem");
            }

        } else {
            try {

                Thread.sleep(3000);
                synchronized (res1) {
                    System.out.println("student2 has acc" + res1);
                    Thread.sleep(3000);
                    synchronized (res2) {
                        System.out.println("student2 has acc" + res2);
                    }
                    Thread.sleep(3000);
                    synchronized (res3) {
                        System.out.println("student1 has acc" + res3);
                    }
                }
            } catch (Exception e) {
                System.out.println("some isssue");
            }
        }

    }

}

public class Launchmulti6 {

    public static void main(String[] args) {
        Library li = new Library();

        Thread t1 = new Thread(li);
        Thread t2 = new Thread(li);
        t1.setName("student1");
        t2.setName("student2");
        t1.start();
        t2.start();
    }
}