// take helper stack
//while pushing push in normal stack and in min stack if top element is greater than new element or empty
//in pop if top of both are equal then only pop from min stack 
//the idea is min stack gives minimum element in constant time
//desginMinStack - pop(), push(), getMin(), top()

class Solution {

    Stack<Integer> st =new Stack();
    Stack<Integer> st1=new Stack();

    public void push(int x) {
        st.push(x);
        if(st1.isEmpty() || st1.peek()>=x)
            st1.push(x);
    }

    public void pop() {
        
        if(!st1.isEmpty() && st.peek().equals(st1.peek()))
          st1.pop();
        if(!st.isEmpty())
          st.pop();
        
    }

    public int top() {
        if(st.isEmpty())
        return -1;
        else
        return st.peek();
    }

    public int getMin() {
        if(st1.isEmpty())
         return -1;
         else
        return st1.peek();
    }
}
