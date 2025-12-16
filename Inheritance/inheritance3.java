class Demo1 {
    int a;
    int b;

    public Demo1() {
        System.out.println("Parent class");
    }

    public Demo1(int x, int y) {
        System.out.println("parameterized parent class called");
        a = x;
        b = y;
    }
}

class Demo2 extends Demo1 {
    int m;
    int n;

    public Demo2() {
        this(10, 20);
        System.out.println("child  class called");
    }

    public Demo2(int x, int y) {
        System.out.println("parameterized of child class called");
        m = x;
        n = y;
    }

}

public class inheritance3 {
    public static void main(String[] args) {
        Demo2 d = new Demo2();
        // Demo2 d2 = new Demo2(10, 20);
    }

}
