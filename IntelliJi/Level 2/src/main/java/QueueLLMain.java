import DS.*;
import static java.lang.IO.print;

void main() {
 QueueLL q = new QueueLL();
 q.Traversing();
 print(q.isEmpty());
 print(q.Dequeue());
 q.Enqueue(10);
 q.Enqueue(20);
 q.Enqueue(30);
 print(q.Dequeue());
 q.Enqueue(40);
 q.Enqueue(50);
 print(q.Dequeue());
 print(q.Dequeue());
 q.Traversing();

}