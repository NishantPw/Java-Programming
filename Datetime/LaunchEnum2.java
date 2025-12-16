enum Result {
    Pass, fail, NR;

    int marks;

    Result() {
        System.out.println("Constructor in enum");
    }

    void setmarks(int marks) {
        this.marks = marks;

    }

    int getmarks() {
        return marks;
    }

}

public class LaunchEnum2 {
    public static void main(String[] args) {

        Result.Pass.setmarks(50);
        int m1 = Result.Pass.getmarks();
        System.out.println(m1);
        int m2 = Result.fail.getmarks();
        System.out.println(m2);
        Result.NR.setmarks(35);
        int m3 = Result.NR.getmarks();
        System.out.println(m3);
    }
}
