package DS;


public class LinkedList {
    Node head;
    public LinkedList(){head = null;}

    //    public void insert_AtTop(Node New){
//        New.next = head;
//        head = New;
//    }
    public void insert_AtEnd(Node New){
        if (head == null) {
            head = New;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = New;
    }
    public void displayAll() {
        Node temp = head;
        while (temp != null) {
            IO.println(temp.data);
            temp = temp.next;
        }
    }
    /// This Method Count occurence and find the last postion
    /// @param data Insert Data of Node
    public void countAndFindLast(int data){
        Node temp = head;
        int count = 0;
        int index=0;
        int lastIndex = -1;
        while(temp!= null){
            if(temp.data == data){count++;  lastIndex = index ;}
            temp = temp.next;
            index++;
        }
        IO.println("Count occurrence of ("+ data+") is "+ count+", The last Position is "+lastIndex);
    }
    public boolean contains(int data){
        Node temp= head;
        while(temp!=null){
            if(temp.data == data) {return true;}
            temp = temp.next;
        }
        return false;
    }
    public LinkedList intersection(LinkedList LL2){
        Node temp = head;
        LinkedList IntersectionLL = new LinkedList();
        if(temp == null || LL2.head == null){ IO.println("Empty list doesn't have intersection"); }
        while(temp!=null){
            if(LL2.contains(temp.data) && !IntersectionLL.contains(temp.data)) {IntersectionLL.insert_AtEnd(new Node(temp.data));}
            temp = temp.next;
        }
        return IntersectionLL;
    }

    public void skipM_deleteN(int M, int N){
        if (M <= 0 || N <= 0) {
            IO.println("M and N must be greater than 0");
            return;
        }
        Node temp = head;
        Node AtSkip;
        int current =0;
        while(temp != null ){ current++;
            if(current ==M){
                AtSkip = temp;
                current = 0;

                while(temp != null){
                    if(current == N) {
                        AtSkip.next = temp.next; temp.next = null;
                        break;
                    }
                    if(current<N && temp.next == null){AtSkip.next = temp.next; temp.next =null;}
                    temp = temp.next;
                    current++;
                }
                current = 0;
                temp = AtSkip;
            }
            temp = temp.next;
        }
    }



}

