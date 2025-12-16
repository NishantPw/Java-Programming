class student {
    private String name;
    private int age;

    public void setAge(int age) {
        this.age = age;

    }

    public void setAge2(int age) {
        this.age = age;

    }

    public void setName(String name) {
        this.name = name;

    }

    public void setName2(String name) {
        this.name = name;

    }

    public int getAge2() {
        return age;

    }

    public int getAge() {
        return age;

    }

    public String getName() {
        return name;
    }

    public String getName2() {
        return name;
    }

    void disp() {
        System.out.println(name + " " + age);
    }

}

public class Demo2 {
    public static void main(String[] args) {
        student obj = new student();
        student obj1 = new student();

        obj.setAge(20);
        obj.setName("Nishu");
        obj1.setAge2(23);
        obj1.setName2("chetan");
        String s = obj.getName();
        int studAge = obj.getAge();
        System.out.println(studAge);
        System.out.println(s);
        String m = obj1.getName2();
        int v = obj1.getAge2();
        System.out.println(m);
        System.out.println(v);

    }

}
