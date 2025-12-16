public class Launch2 {
    Node head;

    class Node {
        int data;
        Node next;

        Node(int d) {
            data = d;
            next = null;
        }
    }

    public void insertatEnd(int newData) {
        Node newNode = new Node(newData);

        if (head == null) {
            head = new Node(newData);
            return;
        }
        newNode.next = null;
        Node temp = head
        ;
        while (temp.next != null) {
            temp = temp.next;

        }
        temp.next = newNode;
        return;

    }

    public void dispaly() {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();

    }

    public static void main(String[] args) {
        Launch2 li = new Launch2();
        li.insertatEnd(34);
        li.insertatEnd(23);
        li.insertatEnd(33);
        System.out.println(" Before the linked list");
        li.dispaly();
        System.out.println();
        li.insertatEnd(78);
        System.out.println("After the link list");
        li.dispaly();

    }
}