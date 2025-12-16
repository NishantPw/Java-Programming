
import java.util.*;

public class LaunchAd {

    public static void main(String[] args) {
        ArrayDeque al1 = new ArrayDeque();
        al1.add(1);
        al1.add(3);
        al1.add(6);

        System.out.println(al1);
        ArrayList al2 = new ArrayList();
        al2.add("Nishu");
        al2.add("chetan");
        al2.add("Rutik");
        al2.add("Hardik");
        System.out.println(al2);

        System.out.println("                                                          ");
        System.out.println(
                "***********************************************************************************************************");

        System.out.println("                                                          ");
        System.out.println("                                                          ");

        ArrayList al3 = new ArrayList();
        al3.addAll(al2);

        al3.add("Nishu");
        al3.add(2);
        al3.add("chetan");
        al3.add(3);
        al3.add("Rutik");
        al3.add(4);
        al3.add("Hardik");
        System.out.println(al3);
        System.out.println(
                "***********************************************************************************************************");
        ArrayList al4 = new ArrayList();
        al4.addAll(al2);
        // ArrayList al4 = new ArrayList();
        al4.add(2, al2);

    }
}
