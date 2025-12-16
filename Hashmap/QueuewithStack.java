import java.util.*;

public class QueuewithStack {
    static Stack<Integer> stack1 = new Stack<>();
    static Stack<Integer> stack2 = new Stack<>();

    static void Enqueue(int data) {
        stack1.push(data);

    }

    static int Dequeue() {
        int ele;
        if (stack1.empty() && stack2.empty()) {
            System.out.println("Queue is empty");
            System.exit(0);

        }
        if (stack2.empty()) {
            while (!stack1.empty()) {
                ele = stack1.pop();
                stack2.push(ele);

            }

        }
        ele = stack2.pop();

        return ele;
    }

    public static void main(String[] args) {
        QueuewithStack q = new QueuewithStack();

        q.Enqueue(4);
        q.Enqueue(6);
        q.Enqueue(8);
        q.Enqueue(10);
        q.Enqueue(12);

        System.out.println(q.Dequeue());

    }
}
