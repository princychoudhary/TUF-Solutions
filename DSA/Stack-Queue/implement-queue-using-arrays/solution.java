class ArrayQueue {
    int[] arr;
    int front;
    int capacity;
    int rear;
    public ArrayQueue() {
        capacity = 1000;
        front = 0;
        rear = -1;
        arr = new int[capacity];
    }

    public void push(int x) {
       if(rear == capacity -1) return;
       else{
         rear++;
         arr[rear] = x;
       }
    }

    public int pop() {
        if(front > rear){
            System.out.println("Queue is empty");
            return 0;
        }
    
        int x = arr[front];
        front++;
      return x;
    }

    public int peek() {
       if(front > rear) {
         System.out.println("Queue is empty");
        return 0;
       }
       else{
        return arr[front];       } 
    }

    public boolean isEmpty() {
        return front > rear;
    }
}
