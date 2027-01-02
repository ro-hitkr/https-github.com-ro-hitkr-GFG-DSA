class MyQueue {
    private int front = 0;
    private int rear = -1;
    private int[] arr;
    private int size=0;

    public MyQueue(int n) {
        arr = new int[n];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == arr.length;
    }

    public void enqueue(int x) {
        if (isFull()) {
            return; // Queue overflow
        }
       rear = (rear+1) % arr.length;
       arr[rear] = x;
       size++;
    }

    public void dequeue() {
        if (isEmpty()) {
            return; // Queue underflow
        }
       front = (front+1)%arr.length;
       size--;
       if(size == 0){
           front = 0;
           rear = -1;
       }
    }

    public int getFront() {
        if (isEmpty()) {
            return -1;
        }
        return arr[front];
    }

    public int getRear() {
        if (isEmpty()) {
            return -1;
        }
        return arr[rear];
    }
}