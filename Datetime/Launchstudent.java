//package Datetime;

import java.util.*;

class Student {
    int age;
    int marks;
    String name;

    public Student(int age, int marks, String name) {
        this.age = age;
        this.marks = marks;
        this.name = name;
    }

    public int getmarks() {
        return marks;
    }

    public int getage() {
        return age;

    }

    public String getname() {
        return name;
    }

    public String toString() {
        return (marks + " " + age + " " + name);
    }
}

class Alpha implements Comparator<Student> {
    public int compare(Student a, Student b) {
        if (a.age > b.age)
            return 1;
        else
            return -1;
    }
}

public class Launchstudent {
    public static void main(String[] args) {
        Student st1 = new Student(21, 49, "chetan");
        Student st2 = new Student(22, 50, "mayur");
        Student st3 = new Student(21, 40, "pratik");

        List<Student> li = new ArrayList<Student>();
        li.add(st1);
        li.add(st2);
        li.add(st3);
        System.out.println(li);
        Alpha a = new Alpha();
        Collections.sort(li, a);
        System.out.println(li);
    }
}
