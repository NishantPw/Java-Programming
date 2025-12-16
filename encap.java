class student {
    private int age;
    private String name;

    public void show1(int age) {
        this.age = age;

    }

    public void show1(String name) {
        this.name = name;
    }

    public void dem() {
        System.out.println(age + " " + name);
    }

    public void dataset() {
        age = 20;
        name = "Nishant";
        System.out.println(name + " " + age);
    }

    public void get() {
        age = 20;
        name = "sakshi";
        System.out.println(name + " " + age);
    }

    public void demo() {
        age = 27;
        name = "Pooja";
        System.out.println(name + " " + age);
    }

    public void put() {
        age = 22;
        name = "Hardik";
        System.out.println(name + " " + age);
    }

    public void write() {
        age = 23;
        name = "chetan";
        System.out.println(name + " " + age);
    }

    public void read() {
        age = 28;
        name = "Rutik chhotu";
    }

    public void show() {
        System.out.println(name + " " + age);
    }

}

class encap {
    public static void main(String[] args) {
        student obj = new student();
        student obj1 = new student();

        obj1.show1(25);
        obj1.show1("Nishant");
        obj1.dem();
        obj.dataset();
        obj.get();
        obj.demo();
        obj.put();
        obj.read();
        obj.show();
        obj.write();

    }

}