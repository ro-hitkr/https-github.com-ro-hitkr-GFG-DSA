/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node(int d) {
        data = d;
        next = null;
    }
}*/

class Solution {
    Node getMiddle(Node head) {
            // code here
            
            Node slow = head;
            Node fast = head;

            while(fast!=null && fast.next!=null){
                slow = slow.next;
                fast = fast.next.next;
            }
            return slow;
        }
    public boolean isPalindrome(Node head) {
        // code here
        if(head == null && head.next == null){
            return true;
        }
        
        Node mid = getMiddle(head);
        
        Node prev = null;
        Node curr = mid;
        Node next;
        while(curr!=null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        
    Node right = prev;
    Node left = head;
    while(right!=null){
        if(left.data!=right.data){
            return false;
        }
        left = left.next;
        right = right.next;
    }
        return true;
    }
}