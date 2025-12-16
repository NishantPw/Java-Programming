public class Launchlink1 {

    Node head;

    class Node {

        int data;
        Node next;

        Node(int d) {
            data = d;
            next = null;
        }

    }

    public void Insertatend(int newData) {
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

    // implementation of insertion at begging
    public void insertatbeginning(int newData) {
        Node newNode = new Node(newData);
        newNode.next = head;
        head = newNode;

    }

    // implementation of insertion at any after
    public void insertAfter(Node prev_Node, int newData) {
        Node newNode = new Node(newData);
        if (prev_Node == null) {
            System.out.println("The previous nod ecan not contain null values");
            return;
        }
        newNode.next = prev_Node.next;
        prev_Node.next = newNode;

    }

    public void DeletionNode(int position) {
        if (head == null) {
            return;

        }
        // Deletion node for begining
        Node temp = head;
        if (position == 0) {
            head = temp.next;
            return;
        }

        // Deletion node for ending
        for (int i = 0; temp != null && i < position - 1; i++) {
            temp = temp.next;
        }
        if (temp == null && temp.next == null) {
            return;
        }
        temp.next = temp.next.next;

    }

    // Reversal of a link list
    public void reversal() {
        Node curr = head;
        Node prev = null;
        Node nextptr = null;

        while (curr != null) {
            nextptr = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextptr;
        }
        head = prev;
    }

    public void RecursiveRev(Node curr, Node prev) {
        if (curr.next == null) {
            head = curr;
            curr.next = prev;
            return;
        }
        Node nextPtr = curr.next;
        curr.next = prev;
        RecursiveRev(nextPtr, curr);
    }

    // Implementation of middle Node of linklist
    public void Middle() {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

        }
        System.out.println("Middle node of the linklist is " + slow.data);
    }

    // Implementtion for Cycle detection in linklist
    public void FloyrdCycle() {

        Node slow = head;
        Node fast = head;
        int flag = 0;
        while (slow != null && fast != null && fast.next != null) {
            if (slow == fast) {
                flag = 1;
                break;
            }
        }
        if (flag == 0) {
            System.out.println("No loop is detected");
        } else {
            System.out.println("Loop is Detected");
        }
    }

    public void display() {
        Node current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }

    }

    public static void main(String[] args) {
        Launchlink1 li = new Launchlink1();
        li.Insertatend(2);
        li.Insertatend(32);
        li.Insertatend(45);
        li.Insertatend(50);
        System.out.println("It is number before insert new node");
        li.display();
        li.Insertatend(1);
        li.insertatbeginning(14);
        li.insertatbeginning(13);

        System.out.println("It is number after insert new node");
        li.display();

        li.insertAfter(li.head.next.next, 3);
        System.out.println("It is number after insert at any node");
        li.display();

        li.DeletionNode(2);
        System.out.println("Deletion of a node from linklist ");
        li.display();
        System.out.println();
        li.reversal();
        System.out.println("Reversal of an linklist");
        li.display();
        li.RecursiveRev(li.head, null);
        System.out.println("REversal linklist using recursive method");
        li.display();
        li.Middle();
        Node temp = li.head;
        while (temp.next != null) {
            temp = temp.next;

        }
        temp.next = li.head;
        li.FloyrdCycle();
        System.out.println();

    }
}