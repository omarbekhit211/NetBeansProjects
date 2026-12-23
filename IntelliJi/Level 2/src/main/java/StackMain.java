import DS.*;
void main() {
    Stack s =  new Stack(5);
    System.out.println(s.isEmpty());
    s.push(500);
    s.push(1000);
    s.push(1500);
    s.push(6000);
    s.push(8000);
    s.push(7000);
    s.pop();
    s.push(700000);
    s.top();
    System.out.println(s.isEmpty());
    System.out.println(s.isFull());
}