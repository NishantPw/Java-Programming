class student {
    private int age;
    private String name;

    void setAge(int age) {
        this.age = age;
    }

    void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }
}

public class Demo6 {
    public static void main(String[] args) {
        student ob = new student();
        ob.setAge(18);
        ob.setName("Nishant");
        System.out.println("Enter the age of person : " + ob.getAge());
        System.out.println("Enter the name of person : " + ob.getName());
    }

}
