class student {
    private int age;
    private String name;

    public student() {
        System.out.println("default constructor");
        age = 20;
        name = "Nishant";

    }

    public student(String name) {
        this.name = name;
    }

    public student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void disp() {
        System.out.println(name);
        System.out.println(age);

    }

}

class overload {
    public static void main(String[] args) {

        student s = new student();
        s.disp();
        student s1 = new student("chetan");
        s1.disp();
        student s2 = new student("rutik", 19);
        s2.disp();
    }
}