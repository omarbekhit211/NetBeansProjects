package DS;
public class HashTable {
    //Open Adressing
    Integer[] arr;
    public LinkedList[] ll;
    //if i write its equation as every thing in start is 0 or null and when i called it are it will calc or in the first start only,so it is uncorrect answer??
    double loadfactor ;
    public enum collision_way {LinearProbing(), QuadraticProbing(),DoubleHashing(),Chaining()}
    private collision_way saved;


        public HashTable(int size,collision_way type){
            arr = new Integer[size];
            ll =new LinkedList[arr.length];

            saved = type;
        }
            public boolean isEmptySlot(int index){
                return arr[index] == null;
            }
            /// Its Job Store the @val in the spare index
            /// @param val the value
            public void add(int val) {
                //if full condition
                // if is empty add if  not add and make openAddressing
                int index = val % arr.length;
                //Chaining
                    if(saved.equals(collision_way.Chaining)) {
                    chaining(index, val);
                    return;
                }
                if (isEmptySlot(index)) {
                    arr[index] = val;
                }
                // else
                else{
                    //make open adressing
                    if (saved.equals(collision_way.LinearProbing)) {
                        int linear = LinearProbing(index);
                        if( linear == -1) {
                            System.out.println("The Slots is Full");return ;
                        }
                        arr[linear] = val;
                    }
                    else if (saved.equals(collision_way.QuadraticProbing)) {
                        int quad = QuadraticProbing(index);
                        if( quad == -1) {
                            System.out.println("The Slots is Full");return ;
                        }
                        arr[quad] = val;
                    }
                    else if (saved.equals(collision_way.DoubleHashing)) {
                        int doubleH = DoubleHashing(index, val);
                        if( doubleH == -1) {
                            System.out.println("The Slots is Full");return ;
                        }
                        arr[doubleH] = val;
                    }
                }
            }
            //In Search, it should search till it found empty slot then it not exist on HT
            /// Its Job Out the Spare Index
            public int LinearProbing(int index){
                for(int i=1; i<arr.length;i++)  {
                    int d = (index+i)%arr.length;
                    if(isEmptySlot(d)) {return index= d;}

                }
                return -1;
            }
            public int QuadraticProbing(int index){
                int d;
                //when i make it plus one it work fine and not show error,so what should i do to not make it loop without benefit and when i stop it as i make for loop less than arr.size
                // arr.length+1
                // <= arr.length
                for(int i= 1; i<arr.length; i++){
                    d= (index + i * i )%arr.length;
                    if(isEmptySlot(d)){return index= d;}
                }
                return -1;
            }
            public int DoubleHashing(int index, int val){
                int d;
                for(int i=1; i<arr.length; i++){
                    d = index + i * (val%arr.length);
                    if(isEmptySlot(d)) {return index = d;}
                }
                return -1;
            }
            public void chaining(int index, int val){
                if(ll[index] ==null){
                LinkedList l = new LinkedList();
                    ll[index] = l;
                    l.insert_AtEnd(new Node(val));
                    return;
                }

                ll[index].insert_AtEnd(new Node(val));
            }
            public void getchainingLL(){
                for(int i =0; i<arr.length;i++){
                    ll[i].displayAll();
                }

            }
            public void Traversing(){
                for(int i = 0 ; i<arr.length; i++){
                    IO.println(arr[i]);
                }

            }
            public Integer countOfReserved(){
                int count= 0;
                for(int i = 0 ; i<arr.length; i++){
                    if(!isEmptySlot(i)) count++;
                }
                return  count;
            }
            public double getLoadfactor(){
                return loadfactor= (double)countOfReserved()/arr.length;
            }


}

