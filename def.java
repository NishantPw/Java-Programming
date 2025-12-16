class demo {
    private int a;
    private int b;

    public demo() {
        System.out.println("Zero parameter constructor no any argument pass");

    }

    public demo(int a, int b) {
        this.a = a;
        this.b = b;

    }

    void disp() {
        System.out.println(a);
        System.out.println(b);
    }

}

class def {

    public static void main(String[] args) {
        demo d = new demo();

        d.disp();
        demo d2 = new demo(10, 30);
        d2.disp();
    }
}