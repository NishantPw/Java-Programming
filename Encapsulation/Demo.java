class student {
    private String name;
    private int age;

    public void setData() {
        this.name = "Nishu";
        this.age = 20;

    }

    void disp() {
        System.out.println(name + " " + age);
    }

}

public class Demo {
    public static void main(String[] args) {
        student obj = new student();
        student obj1 = new student();
        obj.setData();
        obj.disp();
        obj1.setData();
        obj1.disp();

    }

}