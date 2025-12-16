enum result {
    pass, fail, nr;

    int marks;

    result() {
        // this.marks=marks;
        System.out.println("enum of constructor");

    }

    void setMarks(int marks) {
        this.marks = marks;
    }

    int getmarks() {
        return marks;
    }

}

public class Launchem2 {
    public static void main(String[] args) {
        result.pass.setMarks(50);
        int m = result.pass.getmarks();
        System.out.println(m);
        int m2 = result.fail.getmarks();
        System.out.println(m2);

        result.nr.setMarks(35);
        int m3 = result.nr.getmarks();
        System.out.println(m3);
    }
}
