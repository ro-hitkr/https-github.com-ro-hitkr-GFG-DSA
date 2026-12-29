/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node(int x) {
        data = x;
        next = null;
    }
} */

class Solution {
    public int getKthFromLast(Node head, int k) {
        // code here
        if(head == null || k<=0){
            return -1;
        }
        
        int size = 0;
       
        Node temp = head;
        while(temp!=null){
            temp = temp.next;
            size++;
        }
         if(k>size){
            return -1;
        }
        if(k == 1 && size == 1){
            return head.data;
        }
        
        
        int iToFind = size-k;
        Node curr = head;
        for(int i=1;i<=iToFind;i++){
            curr = curr.next;
        }
        return curr.data;
    }
}