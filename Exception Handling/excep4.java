class Demo {
    public void a() throws Exception {
        b();

    }

    public void b() throws Exception {
        int num1 = 4;
        int num2 = 0;
        int result = num1 / num2;
    }
}

public class excep4 {
    public static void main(String[] args) {
        Demo d = new Demo();
        try {
            d.a();

        } catch (Exception e) {
            System.out.println("Can't divisible by zero");
        }
    }
}
