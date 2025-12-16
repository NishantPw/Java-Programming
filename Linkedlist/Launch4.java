public class Launch4 {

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
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
        return;

    }

    // implmentation linklist at begining
    public void insertatBeginning(int newData) {
        Node newNode = new Node(newData);
        newNode.next = head;
        head = newNode;
    }

    public void display() {

        Node temp = head;
        while (temp != null) {

            System.out.println(temp.data + " ");
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        Launch4 list = new Launch4();
        list.insertatEnd(20);
        list.insertatEnd(87);
        list.insertatEnd(76);

        System.out.println("Before the linklist");
        list.display();
        System.out.println();

        System.out.println("After the link list");
        list.insertatEnd(54);
        list.insertatBeginning(65);

        list.display();
    }
}
