import java.util.PriorityQueue;

public class Launchpriorityqueue {
    public static void main(String[] args) {
        PriorityQueue pq = new PriorityQueue<>();
        pq.add(8);
        pq.add(97);
        pq.add(90);
        pq.add(9);
        pq.add(55);
        pq.add(76);
        pq.add(76);

        pq.add(88);
        pq.add(87);
        pq.add(21);
        pq.add(32);
        pq.add(23);
        pq.add(442);

        pq.add(4242);
        pq.add(424);
        pq.add(432);
        pq.add(4224);
        pq.add(388);
        pq.add(24554);
        pq.add(234);
        pq.add(23);
        pq.add(412);
        pq.add(22);
        pq.add(34);
        System.out.println("Elements in sorted order:");
        while (!pq.isEmpty()) {
            System.out.print(pq.poll() + " ");
        }
    }
}