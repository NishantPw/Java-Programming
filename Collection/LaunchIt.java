import java.util.ArrayList;

import java.util.*;

/**
 * LaunchIt
 */
public class LaunchIt {

    public static void main(String[] args) {
        ArrayList al1 = new ArrayList();
        al1.add(1);
        al1.add(3);
        al1.add(6);

        System.out.println(al1);

        Iterator itr = al1.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        ListIterator litr = al1.listIterator(al1.size());
        while (litr.hasPrevious()) {
            System.out.println(litr.previous());
        }

    }
}