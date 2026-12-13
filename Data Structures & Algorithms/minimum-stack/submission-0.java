class MinStack {

    Stack<Integer> stack;
    Stack<Integer> minStack;

    public MinStack() {

        stack = new Stack<>();
        minStack = new Stack<>();
        
    }
    
    public void push(int val) {
        this.stack.push(val);


        if(minStack.size() == 0){
            this.minStack.push(val);
        }else{

            int smallestInMinStack = this.minStack.peek();
            int smallerNum = Math.min(val, smallestInMinStack);
            this.minStack.push(smallerNum);
        }
        
    }
    
    public void pop() {
        this.stack.pop();
        this.minStack.pop();
    }
    
    public int top() {
        return this.stack.peek();
        
    }
    
    public int getMin() {

        return this.minStack.peek();


        
    }
}
