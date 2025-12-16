
class app {

    public void show() {
        System.out.println("in show");
    }

    static class B {
        public void Displays() {
            System.out.println("in Display is a method that called class B and class B is the inner class of class A");
        }

    }
}

public class innerclass {
    public static void main(String[] args) {
        app obj = new app();
        app.B obj1 = new app.B();
        obj.show();
        obj1.Displays();
    }

}
