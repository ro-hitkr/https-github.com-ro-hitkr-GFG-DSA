/* Structure of linked list Node
class Node {
    int data;
    Node next;

    Node(int val) {
        data = val;
        next = null;
    }
}*/

class myStack {
    public static Node head;
    public static Node tail;


    public myStack() {
        // Initialize your data members
        head = null;
        tail = null;
    }

    public boolean isEmpty() {
        // check if the stack is empty
        return head == null;
    }

    public void push(int x) {
        // Adds an element x at the rear of the stack.
        Node newNode = new Node(x);
        if(isEmpty()){
            head = tail = newNode;
            return;            
        }
        newNode.next = head;
        head = newNode;
    }

    public void pop() {
        // Removes the front element of the stack.
        if(isEmpty()){
            return;
        }
        int top = head.data;
        head = head.next;
    }

    public int peek() {
        // Returns the front element of the stack.
        // If stack is empty, return -1.
        if(isEmpty()){
            return -1;
        }
        return head.data;
    }

    public int size() {
        // Returns the current size of the stack.
        if(isEmpty()){
            return 0;
        }
        Node temp = head;
        int count = 0;
        while(temp!=null){
            count++;
            temp = temp.next;
        }
        return count;
    }
}
