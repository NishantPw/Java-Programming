public class stat {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        int c = 18;
        int d = 65;
        int age = 17;
        if (a == b) {
            System.out.println(a);
        } else {
            System.out.println(b);
        }
        int result = 30;

        if (result == a + b) {
            System.out.println("Result is:" + a + b);
        } else {
            System.out.println("Both the int value not same");
        }
        if (age > 18 && age < 65) {
            System.out.println("you are addult");
        } else if (age > 65) {
            System.out.println("you are old man");
        } else {
            System.out.println("you are a child");
        }
        if (b > a && b < c) {
            System.out.println("you are youunger now");
        } else if (c < d && d > 64) {
            System.out.println("you are older now");
        } else {
            System.out.println("you are a child");
        }
    }
}
