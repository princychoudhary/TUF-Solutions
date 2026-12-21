class ArrayStack {
    int[] arr;
    int top;
    int capacity;
    public ArrayStack() {
        capacity = 1000;
        arr = new int[capacity];
        top = -1;
    }

    public void push(int x) {
       if (top == capacity-1){
         System.out.println("Stack Overflow");
        return;
       }
       else{
        top++;
        arr[top] = x;
       }
    }

    public int pop() {
      if(top == -1){
        System.out.println("Stack is empty");
        return -1;
      }
       int x = arr[top];
       top--;
       return x;
    }

    public int top() {
          if(top == -1){
        System.out.println("Stack is empty");
        return -1;
      }
       return arr[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }
}
