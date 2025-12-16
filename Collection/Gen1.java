import java.util.ArrayList;

class student {
    String name = "Nishu";
    int id = 25;
}

class emp {
    String name;
    int id;
}

public class Gen1 {
    public static void main(String[] args) {
        student st1 = new student();
        student st2 = new student();
        emp e = new emp();

        ArrayList<student> al = new ArrayList<student>();
        al.add(st1);

        al.add(st2);
    }

}
