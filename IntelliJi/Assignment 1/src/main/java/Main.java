void main() {
    // ---------- countAndFindLast ----------
    LinkedList list1 = new LinkedList();
    list1.insert_AtEnd(new Node(5));
    list1.insert_AtEnd(new Node(10));
    list1.insert_AtEnd(new Node(5));
    list1.insert_AtEnd(new Node(20));//
    list1.insert_AtEnd(new Node(5));//
    list1.insert_AtEnd(new Node(30));


    IO.println("List 1:");
    list1.displayAll();
    list1.countAndFindLast(5);
    list1.countAndFindLast(30);
    list1.countAndFindLast(99);

    LinkedList emptyList = new LinkedList();
    IO.println("Empty list:");
    emptyList.displayAll();
    emptyList.countAndFindLast(10);

    // ---------- intersection ----------
    LinkedList a = new LinkedList();
    a.insert_AtEnd(new Node(10));
    a.insert_AtEnd(new Node(20));
    a.insert_AtEnd(new Node(30));
    a.insert_AtEnd(new Node(40));
    a.insert_AtEnd(new Node(20));

    LinkedList b = new LinkedList();
    b.insert_AtEnd(new Node(20));
    b.insert_AtEnd(new Node(40));
    b.insert_AtEnd(new Node(50));
    b.insert_AtEnd(new Node(20));

    IO.println("List A before:");
    a.displayAll();
    IO.println("List B before:");
    b.displayAll();

    LinkedList result = a.intersection(b);

    IO.println("Intersection:");
    result.displayAll();
    IO.println("List A after:");
    a.displayAll();
    IO.println("List B after:");
    b.displayAll();

    // intersection with an empty list
    IO.println("Intersection with empty list:");
    a.intersection(emptyList).displayAll();

    //    SkipM_deleteN method (Bonus)
    LinkedList s1 = new LinkedList();
    for (int i = 1; i <= 10; i++) { s1.insert_AtEnd(new Node(i)); }
    IO.println("Skip list 1 before (M=2, N=2):");
    s1.displayAll();
    s1.skipM_deleteN(2, 2);
    IO.println("Skip list 1 after:");
    s1.displayAll();

    LinkedList s2 = new LinkedList();
    for (int i = 1; i <= 9; i++) { s2.insert_AtEnd(new Node(i)); }
    IO.println("Skip list 2 before (M=3, N=2):");
    s2.displayAll();
    s2.skipM_deleteN(3, 2);
    IO.println("Skip list 2 after:");
    s2.displayAll();

    LinkedList s3 = new LinkedList();
    for (int i = 1; i <= 8; i++) { s3.insert_AtEnd(new Node(i)); }
    IO.println("Skip list 3 before (M=1, N=3):");
    s3.displayAll();
    s3.skipM_deleteN(1, 3);
    IO.println("Skip list 3 after:");
    s3.displayAll();


}