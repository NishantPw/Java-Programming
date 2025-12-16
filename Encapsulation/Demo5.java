class student {
    private int age;
    private String name;

    student() {

        int age;
        String name;
    }

    void disp(int a) {
        name = "ravi";
        age = a;

    }

    void disp3(int b) {
        age = b;
        name = "rahul";

    }

    void show() {
        System.out.println(age + " " + name);
    }
}

public class Demo5 {
    public static void main(String[] args) {
        student obj = new student();
        student obj2 = new student();

        obj.disp(18);
        obj2.disp3(80);
        obj2.show();
        obj.show();
    }

}
