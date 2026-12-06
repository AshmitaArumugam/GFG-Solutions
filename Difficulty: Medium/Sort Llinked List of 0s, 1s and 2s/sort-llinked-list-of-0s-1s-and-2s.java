/*
class Node {
    int data;
    Node next;

    Node(int d)
    {
        data = d;
        next = null;
    }
}*/

class Solution {
    public Node segregate(Node head) {
        // code here
        Node dzero=new Node(-1);
        Node done=new Node(-1);
        Node dtwo=new Node(-1);
        
        Node zero=dzero;
        Node one=done;
        Node two=dtwo;
        
        Node temp=head;
        while(temp!=null)
        {
            if(temp.data==0)
            {
                zero.next=temp;
                zero=zero.next;
            }
            else if(temp.data==1)
            {
                one.next=temp;
                one=one.next;
            }
            else
            {
                two.next=temp;
                two=two.next;
            }
            temp=temp.next;
        }
        zero.next=(done.next==null)?dtwo.next:done.next;
        one.next=dtwo.next;
        two.next=null;
        return dzero.next;
        
    }
}