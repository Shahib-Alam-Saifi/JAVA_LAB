package Doubly_Linked_List;
class Node{
    int val;
    Node next;
    Node prev;
}
public class q1 {
public static void main(String[] args) {
        // print doubly linked list
    Node head=null;
    
    Node prev=null;
    int n=5;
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
    while(temp!=null){
        System.out.print(temp.val+"<-->");
        temp=temp.next;
        System.out.print(" ");
    }
    System.out.println("null");
    // backward
    while(tail!=null){
        System.out.print(tail.val+"<-->");
        tail=tail.prev;

    }
    System.out.println("null");

    // temp=head;
    // while(temp!=null){
    //     System.out.println(temp.val+"<-->");
    //     temp=temp.prev;
    // }
}
}
