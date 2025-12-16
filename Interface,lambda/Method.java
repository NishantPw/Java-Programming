
interface A {
    default void show() {
        System.out.println("Default method are called:-----------------------------------");
    }

    static void Display() {
        System.out.println("Static method are called:-----------------------------------");
    }
}

class B implements A {

}

public class Method {

    public static void main(String[] args) {
        A obj = new B();
        obj.show();
        A.Display();

    }
}
