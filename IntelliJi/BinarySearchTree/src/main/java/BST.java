import DS.QueueLL;

public class BST   {
    BST_Node root;

    public BST (){

    }
//    public BST_Node[] BFT_Traverseing(BST_Node root){
//        QueueLL q = new QueueLL();
//        q.Enqueue(root.data);
//
//        while(!root.left.isEmpty()) System.out.println(q.Dequeue());
//
//
//
//    }
    public boolean isEmpty(){
        if(root == null) {return true;}
        return false;
    }
}
