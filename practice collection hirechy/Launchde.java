import java.util.ArrayDeque;

public class Launchde {
    public static void main(String[] args) {
        ArrayDeque ad = new ArrayDeque<>();
        ad.add(200);
        ad.add(300);
        System.out.println(ad);
        ad.addFirst(800);
        ad.addLast("java");
        ad.offer(600);
        // ad.offerlast(856);
        System.out.println(ad);
        System.out.println("india");
    }
}
