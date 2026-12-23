import java.util.EmptyStackException;
public class  Stack {
    //Fields
    private int top;
    private char[] arr;
    //Constructor
    public Stack(int size){
        top= -1;
        arr = new char[size];
    }
    //Methods
    public boolean isEmpty(){
        return top==-1;
    }
    public boolean isFull(){
        return  top == arr.length -1;
    }

    public void push(char Char){
        if(isFull()) {
            System.out.print("The Stack is Full already, ");throw new IllegalStateException();}
        top+=1;
        arr[top] = Char;
    }
    public char pop(){
        if(isEmpty()) {
            System.out.print("The Stack is Empty already, ");throw new EmptyStackException();}
        char Char = arr[top];
        top-=1;
        return  Char;
    }
    public  String reverseString(String text){
        char[] arrOfChar = new char[text.length()];
        Stack s = new Stack(text.length());
        for(int i=0; i<text.length();i++) {s.push(text.charAt(i));}
        for(int i =0; i<text.length(); i++) arrOfChar[i]=s.pop();
        return new String(arrOfChar);
    }
    public void balancedParenthesesChecker(String text){
        Stack s = new Stack(text.length());

        for(int i =0; i<text.length(); i++){
            char c= text.charAt(i);
            if(c =='['||c=='{'||c=='(') s.push(c);


            else if(c==']'||c=='}'||c==')') {
                if (s.isEmpty()) {
                    System.out.println("Not Balanced");
                    return;
                }
                char top = s.pop();
            if(c==']'&&top!='[')  { System.out.println("Not Balanced"); return; }
            if(c=='}'&& top!='{') { System.out.println("Not Balanced"); return; }
            if(c==')'&& top!='(') { System.out.println("Not Balanced"); return; }

            }
        }
        if(s.isEmpty()) System.out.println("Balanced");
        else System.out.println("Not Balanced");
        }
}






