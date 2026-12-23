package DS;
public class StackLL {
   Node top = null;
    public boolean isEmpty(){
       return top ==null;
    }
    public  void push(int data){
        Node n = new Node(data);
//        if(isEmpty()) {top = n; return;}
        n.next = top;
        top = n;
    }
    public int pop(){
        if(isEmpty()) return -1;
        Node temp = top;
        top = top.next;
        // free(temp)
        return temp.data;
    }
    public void top(){
        if(isEmpty()){ IO.print("The LL is Empty"); return;}
        IO.print(top.data);
    }
    public void Traversing(){
        Node temp = top;
        while (temp != null) {
            IO.print(temp.data);
            temp = temp.next;
        }
    }
}
