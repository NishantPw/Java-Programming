import java.util.ArrayDeque;
import java.util.Deque;

public class Dequeimp {
    public static void main(String[] args) {
        Deque<Integer> d = new ArrayDeque<>();
        d.addFirst(10);
        d.addFirst(20);
        d.addFirst(30);
        d.addFirst(40);
        d.addLast(50);

        System.out.println("Insert element in deque are " + d);

        d.removeFirst();
        System.out.println("Deque output look like after deletion " + d);

    }
}
