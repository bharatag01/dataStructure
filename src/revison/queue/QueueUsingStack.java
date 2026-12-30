/*
will take two stack , and push always in main stack and pop always from helper stack. if helper stack is empty then pop all elements from main stack and push in helper stack.
TC is always 1 of each operation but when pop all elemnets from main stack to helper stack is N but total average TC is 1.
*/

static class UserQueue {
    /** Initialize your data structure here. */
    static Stack<Integer> st;
    static Stack<Integer> hst;

    UserQueue() {
        st=new Stack();
        hst=new Stack();
    }
    
    /** Push element X to the back of queue. */
    static void push(int X) {
        st.push(X);
    }
    
    /** Removes the element from in front of queue and returns that element. */
    static int pop() {
        if(!hst.isEmpty())
          return hst.pop();
        else
        {
            while(!st.isEmpty())
            {
                hst.push(st.pop());
            }
                return hst.pop();
         }
    }
    
    /** Get the front element of the queue. */
    static int peek() {
        if(!hst.isEmpty())
          return hst.peek();
        else
        {
            while(!st.isEmpty())
            {
                hst.push(st.pop());
            }
                return hst.peek();
         }
    }
    
    /** Returns whether the queue is empty. */
    static boolean empty() {
        return st.isEmpty() && hst.isEmpty();
    }
}

/**
 * Your UserQueue object will be instantiated and called as such:
 * UserQueue obj = new UserQueue();
 * obj.push(X);
 * int param2 = obj.pop();
 * int param3 = obj.peek();
 * boolean param4 = obj.empty();
 */
