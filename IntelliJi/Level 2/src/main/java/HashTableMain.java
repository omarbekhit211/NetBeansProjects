import  DS.HashTable;
void main() {
    HashTable f = new HashTable(5, HashTable.collision_way.Chaining);
//    System.out.println(f.countOfReserved());
    f.add(1); // 1
    f.add(2); // 2
    f.add(3); //3
    f.add(4); // 4
    f.add(6); //1
    f.add(43); //3
    f.add(50); //0
    f.add(55); //0
    f.getchainingLL();
    System.out.println(f.countOfReserved());
    System.out.println(f.getLoadfactor());
}