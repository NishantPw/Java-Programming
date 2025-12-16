public class practice {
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

      if(head==null){
        head=new Node(newData);
        return ;
      }

      newNode.next=null;
      Node temp=head;
      while(temp.next!=null){
        temp=temp.next;
      }

    public static void main(String[] args) {
        practice list = new practice();
        list.insertatEnd(65);
        list.insertatEnd(65);
        list.insertatEnd(65);
        list.insertatEnd(65);
        list.dispaly();

        list.insertatEnd(65);
        list.dispaly();
    }
}
}