class MyStack {
    // Define your stack
    private ArrayList<Integer> stack;
    
    public MyStack(){
        stack = new ArrayList<>();
    }

    public void push(int x) {
        // code here
        stack.add(x);
        
    }

    public void pop() {

        if(!stack.isEmpty()){
            stack.remove(stack.size()-1);
        }
    }

        
    public int peek() {
        // code here
        if(stack.isEmpty()){
            return -1;
        }
        return stack.get(stack.size()-1);
    }
        

    public int getSize() {
        // code here
        
        return stack.size();
        
    }

    public boolean isEmpty() {
        // code here
    return stack.isEmpty();
    }
}