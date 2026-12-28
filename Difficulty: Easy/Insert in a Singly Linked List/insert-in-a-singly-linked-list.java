/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node(int x) {
        this.data = x;
        this.next = null;
    }
} */
class Solution {
    Node tail= null;
    public Node insertPos(Node head, int pos, int val) {
        // code here
        Node newNode = new Node(val);
        if(pos<=1 || head == null){
            newNode.next = head;
            return newNode;
        }
      
      
        Node temp = head;
        int i = 1;
        while(i<pos-1){
            temp = temp.next;
            i++;
        }
        newNode.next= temp.next;
        temp.next = newNode;
        return head;
    }
   
    
}