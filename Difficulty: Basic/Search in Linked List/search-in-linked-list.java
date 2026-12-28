/* Structure of Linked List Node
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}*/

class Solution {
    public boolean helper(Node head, int x){
        if(head == null){
            return false;
        }
        if(head.data == x){
            return true;
        }
        return helper(head.next, x);
      
    }
    public boolean searchKey(Node head, int key) {
        // Code here
     return helper(head, key);
    }
}