package Doubly_Linked_List;

public class q2 {
    // insert a new node at the beginning of the list and at the last of the list
    static void main(String[] args) {
        int n =5;
    Node head=null;
        Node prev=null;
    for(int i=1;i<=n;i++){
        // create a new node
        Node newNode=new Node();
        newNode.val=i*10;
        newNode.next=null;
        newNode.prev=null;
        // check if head is already exist ,if not make head the current
        if(head==null){
            head=newNode;
        }
        // now join the curr Node
        newNode.prev=prev;
        if(prev!=null){
            prev.next=newNode;
            
        }
        prev=newNode;
    }
    Node tail=prev;
    Node temp=head;
        // add at the begining
        Node newNode=new Node();
        newNode.val=179;
        newNode.next=head;
        head.prev=newNode;
        head=newNode;
        temp=head;
        // add at the end
        Node newNode2=new Node();
        newNode2.val=183;
        newNode2.prev=tail;
        tail.next=newNode2;
        tail=newNode2;

        while(temp!=null){
            System.out.print(temp.val+"<-->");
            temp=temp.next;
        }
        System.out.println("null");
        


    
}
}
