//package IO;

class student {
    private int age;
    private String name;
    private String city;

    public student(int age, String name, String city) {
        this.age = age;
        this.name = name;
        this.city = city;
    }

    public String toString() {
        return "Age:  " + age + "  Name :  " + name + "  city :  " + city;
    }
}

public class Launch {

    public static void main(String[] args) {
        student obj = new student(18, "virat", "Nagpur");
        System.out.println(obj);
        student obj2 = new student(24, "cirat", "pune");
        System.out.println(obj2);
    }
}