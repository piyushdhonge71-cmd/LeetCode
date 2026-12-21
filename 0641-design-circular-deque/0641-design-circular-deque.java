class MyCircularDeque {
    int[] ans;
    int front;
    int rear;
    int size;

    public MyCircularDeque(int k) {
        ans =new int[k];
        front = 0;
        rear = k-1;
        size = 0;
        
    }
    
    public boolean insertFront(int value) {
        if(isFull()){
            return false;
        }
        front = (front - 1 + ans.length) % ans.length;
        ans[front] = value;
        size++;
        return true;
    }
    
    public boolean insertLast(int value) {
        if(isFull()){
            return false;
        }
        rear = (rear + 1) % ans.length;
        ans[rear] = value;
        size++;
        return true;
        
    }
    
    public boolean deleteFront() {
        if(isEmpty()){
            return false;
        }
        front = (front + 1) % ans.length;
        size--;
        return true;
        
    }
    
    public boolean deleteLast() {
        if(isEmpty()){
            return false;
        }
        rear = (rear - 1 + ans.length) % ans.length;
        size--;
        return true;
    }
    
    public int getFront() {
        if(isEmpty()){
            return -1;
        }
        return ans[front];
    }
    
    public int getRear() {
        if(isEmpty()){
            return -1;
        }
        return ans[rear];
    }
    
    public boolean isEmpty() {
        return size == 0;
    }
    
    public boolean isFull() {
       return size == ans.length;  
    }
}

/**
 * Your MyCircularDeque object will be instantiated and called as such:
 * MyCircularDeque obj = new MyCircularDeque(k);
 * boolean param_1 = obj.insertFront(value);
 * boolean param_2 = obj.insertLast(value);
 * boolean param_3 = obj.deleteFront();
 * boolean param_4 = obj.deleteLast();
 * int param_5 = obj.getFront();
 * int param_6 = obj.getRear();
 * boolean param_7 = obj.isEmpty();
 * boolean param_8 = obj.isFull();
 */