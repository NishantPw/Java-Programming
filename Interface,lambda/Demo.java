
interface A {

    int num = 6;

    void show();
}

/*
 * class B {
 * int num = 9;
 * 
 * public void show() {
 * System.out.println("In show");
 * }
 * 
 * }
 */
interface x {
    void disp();
}

class B implements A, x {

    public void show() {
        System.out.println(A.num);
        System.out.println("In show");
    }

    public void disp() {
        System.out.println("In disp");
    }

}

public class Demo {
    public static void main(String[] args) {

        // System.out.println(A.num);
        B obj = new B();
        obj.show();
        obj.disp();
    }

}
