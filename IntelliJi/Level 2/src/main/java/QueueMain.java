import DS.*;
void main() throws Throwable {
    Queue q = new Queue(5);
    IO.println(q.isEmpty());
    IO.println(q.isFull());
    q.Enqueue(25);
    q.Enqueue(30);

    q.Enqueue(35);

    q.Enqueue(40);
    q.Traversing();
    IO.println(q.Dequeue());
    IO.println(q.Dequeue());
    q.Traversing();
    IO.println(q.isFull());
    IO.print(q.isEmpty());

}