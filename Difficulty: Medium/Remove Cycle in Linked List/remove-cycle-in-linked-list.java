/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node(int val) {
        data = val;
        next = null;
    }
} */
class Solution {
    public static void removeLoop(Node head) {
        // code here
        Node slow = head;
        Node fast = head;
        boolean cycle = false;
        while(fast!=null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        if(fast == slow){
            cycle = true;
            break;
        }
            
        }
        if(cycle == false){
            return;
        }
        //find meeting point
        slow = head;
       if(slow == fast){
           while(fast.next!=slow){
               fast =fast.next;
               
           }
           fast.next = null;
           return;
       }
       while (slow.next != fast.next) {
                   slow = slow.next;
                   fast = fast.next;
               }
               fast.next = null;
        
    }
}