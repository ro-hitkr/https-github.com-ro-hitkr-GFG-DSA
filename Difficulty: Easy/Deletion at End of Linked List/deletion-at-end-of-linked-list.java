/* Linked List Node Structure
class Node
{
    int data;
    Node next;

    Node(int data)
    {
        this.data = data;
        this.next = next;
    }
}
*/

class Solution {
    public Node removeLastNode(Node head) {
        // code here
        if(head==null || head.next==null){
            return null;
        }
        Node temp = head;
        int i = 1;
        while(temp.next.next!=null){
            temp = temp.next;

        }
        temp.next = null;
        return head;
    }
}