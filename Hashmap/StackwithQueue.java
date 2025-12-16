import java.util.*;

public class StackwithQueue {

    static Queue<Integer> q1 = new LinkedList<>();
    static Queue<Integer> q2 = new LinkedList<>();

    static void add(int data) {

        // move the element from q1 to q2
        while (!q1.isEmpty()) {
            q2.add(q1.peek());
            q1.poll();
        }

        // push the new data to q1
        q1.add(data);

        // move the element from q2 to q1
        while (!q2.isEmpty()) {
            q1.add(q2.peek());
            q2.poll();
        }

    }

    static int remove() {
        if (q1.isEmpty()) {
            System.out.println("queue is underflow");
            System.exit(0);
        }

        int ele = q1.peek();
        return ele;

    }

    public static void main(String[] args) {

        StackwithQueue sq = new StackwithQueue();
        sq.add(23);
        sq.add(24);
        sq.add(25);
        sq.add(26);
        sq.add(27);

        System.out.println("Delete element from the stack is " + sq.remove());
        System.out.println("Delete element from the stack is " + sq.remove());
        System.out.println("Delete element from the stack is " + sq.remove());
        System.out.println("Delete element from the stack is " + sq.remove());

    }
}
