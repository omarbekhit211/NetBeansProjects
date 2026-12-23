void main() {
    Stack s = new Stack(5);
    IO.println("s.isFull() => " + s.isFull());
    IO.println("s.isEmpty() => " + s.isEmpty());

    IO.print("s.push('c') => "); s.push('c');
    IO.print("\ns.push('f') => "); s.push('f');
    IO.print("\ns.push('P') => "); s.push('P');

    IO.println("\ns.pop() => " + s.pop());
    IO.println("s.isEmpty() => " + s.isEmpty());
    IO.println("s.isFull() => " + s.isFull());
    IO.println("s.pop() => " + s.pop());
    IO.println("s.pop() => " + s.pop());
    IO.println("s.isEmpty() => " + s.isEmpty());
//    IO.println(s.pop());
    IO.print("s.push('a') => "); s.push('a');
    IO.print("\ns.push('b') => "); s.push('b');
    IO.print("\ns.push('c') => "); s.push('c');
    IO.print("\ns.push('d') => "); s.push('d');
    IO.print("\ns.push('e') => "); s.push('e');
    IO.println("\ns.isFull() => " + s.isFull());
//    s.push('g');
    IO.print("Test reverseString method => ");
    IO.println(s.reverseString("Assignment of DataStructure"));
    IO.println("Test balancedParenthesesChecker => ");
    IO.print("(omar) => ");s.balancedParenthesesChecker("(omar)");
    IO.print("{[()]} => ");s.balancedParenthesesChecker("{[()]}");
    IO.print("((a+b)*c) => ");s.balancedParenthesesChecker("((a+b)*c)");
    IO.print("{[(])} => ");s.balancedParenthesesChecker("{[(])}");
    IO.print("((() => ");s.balancedParenthesesChecker("((()");

    Scanner input = new Scanner(System.in);
    String inn = input.nextLine();
    IO.print(inn+" => ");s.balancedParenthesesChecker(inn);

}