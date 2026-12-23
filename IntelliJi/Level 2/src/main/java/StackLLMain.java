import DS.StackLL;

import static java.lang.IO.print;

public static void main(String[]args) {
StackLL s = new StackLL();
print(s.isEmpty());
s.Traversing();
s.top();
s.push(50);
s.push(60);
s.push(70);
s.pop();
s.push(80);
s.push(90);
s.pop();
s.pop();
print(s.isEmpty());
s.Traversing();
}