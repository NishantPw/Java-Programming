import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class Launchiterator {

    public static void main(String[] args) {
        ArrayList al = new ArrayList();
        al.add(1);
        al.add("new");
        System.out.println(al);

        for (int i = 0; i < al.size(); i++) {
            System.out.println(al.get(i));
        }
        Iterator itr = al.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        ListIterator li = al.listIterator(al.size());
        while (li.hasPrevious()) {
            System.out.println(li.previous());
        }

    }
}
