package DS;
public class Main {
    public static void main(String[] args) {
        Node n1 = new Node(5000);
        Node head = n1;
        Node n2 = new Node(556);
        Node n3 = new Node(799);
        n1.next = n2;
        n2.next = n3;
//       Node.Traversing(head);
        Node s =new Node(699);
//      head = Node.insert_AtTop(head,s);
//        Node.Traversing(head);
    }
}