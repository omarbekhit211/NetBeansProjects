package DS;
import static java.lang.IO.print;

public class Stack {
    private int top = -1;
    private int[] stack;

    public Stack(int size) {
        stack = new int[size];
    }
    public void top(){
        if(isEmpty()){ return ;}
        print(stack[top]+"\n");

    }
    public void push(int data){
        if(isFull()){print("Stack Is Full Already\n");  return ;}
        top++;
        stack[top] = data;
    }
    public int pop(){
        if(isEmpty()){print("Stack Is Empty Already\n");  return -1;}
        int val = stack[top];
        print(val +"\n");
        top--;
        return val;

    }
    public boolean isEmpty(){
        return top == -1;
    }
    public boolean isFull(){
        return top == (stack.length -1);
    }
}
