class student {
    private String name;
    private int age;

    public void setData(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void disp() {
        System.out.println(name + " " + age);
    }

}

public class Demo1 {
    public static void main(String[] args) {
        student obj = new student();
        student obj1 = new student();
        obj.setData("Nishu", 20);
        obj.disp();
        obj1.setData("Chetan", 23);
        obj1.disp();

    }

}
