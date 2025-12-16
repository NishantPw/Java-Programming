public class LaunchDetect {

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
        // Linklist empty
        if (head == null) {
            head = new Node(newData);
            return;
        }
        // if linklist is not empty
        newNode.next = null;
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
        return;

    }

    // Implementation of cycle Detection
    public void CycleDetect() {
        Node slow = head, fast = head;
        int flag = 0;

        while (slow != null && fast != null && fast.next != null) {

            if (slow == fast) {
                flag = 1;
                break;
            }
        }

        if (flag == 0) {
            System.out.println("Cycle is not Detected");
        } else {
            System.out.println("Cyecle is detected");
        }
    }

    // Displaying the linklist
    public void Display() {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.data + " ");
            temp = temp.next;
        }

    }

    public static void main(String[] args) {
        LaunchDetect ld = new LaunchDetect();
        ld.Insertatend(45);
        ld.Insertatend(65);
        ld.Insertatend(75);
        ld.Insertatend(85);
        ld.Insertatend(90);
        ld.Insertatend(99);
        ld.Display();

        // Implementation for detection
        Node temp = ld.head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = ld.head;
        ld.CycleDetect();
        System.out.println();
    }
}
