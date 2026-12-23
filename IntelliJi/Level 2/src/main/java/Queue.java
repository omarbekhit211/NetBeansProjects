package DS;


public class Queue {
    private int front;
    private int rear;
    private int[] arr;
    private int count;


    public Queue(int size){
        front = rear = -1;
        count = 0;
        arr = new int[size];
    }
    public boolean isEmpty(){
        return (front = rear) ==-1;
    }
    public boolean isFull(){
        return rear == arr.length;
    }
//    private int isSpare(){
//        for(i =0; i<arr.length; i++)
//        {
//            if(arr[i].)
//        }
//
//    }
    public void Enqueue(int x) /*throws java.lang.Throwable*/{

        if(isEmpty()){ front = rear +=1; arr[rear] =x; return;}
        if(isFull()){/* throw new DataStructureException().FullQueueException();*/}
        arr[rear+1]=x;
//        arr[count] = x;
        rear +=1;
        count++;
    }
    public int Dequeue(){
        if(isEmpty()){ throw new RuntimeException();}
        int data = arr[front];
        front+=1;
        return data;

    }
    public void Traversing(){

        for(int i=0;i<=count; i++){
            IO.println(arr[i]);
        }


    }
}
