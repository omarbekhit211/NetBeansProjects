package DS;


public class QueueLL {
    private Node front;
    private Node rear;

    public boolean isEmpty(){
        if(front == rear){
            if(front ==null)
            {return true;} } return false;
//        return (front = rear) == null;
    }
    public void Enqueue(int data){
        Node New = new Node(data);
        if(isEmpty()) { front = rear = New; return;}
        rear.next = New;
        rear = New;
        }
    public int Dequeue(){
        if(isEmpty()){return -1;}
        else if(front == rear){int data =  front.data; rear = front = null; return data;}
        int data = front.data;
        front = front.next;
        return  data;

    }
    public void Traversing(){
        Node temp = front;
        while(temp != null){IO.print(temp.data);temp = temp.next;}
    }
}
