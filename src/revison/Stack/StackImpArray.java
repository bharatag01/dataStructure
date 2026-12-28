package stack;

public class StackImpArray {

    int arr[]=new int[5];
    int size=arr.length;
    int top=-1;

    public void push(int x)
    {
        if(top < size) {
            top++;
            arr[top] = x;
        }
        else
            return;
    }
    public void pop()
    {
        if (top==-1) return;
        else
            top--;
    }
    public boolean isEmpty()
    {
        return top==-1;
    }

    public int top()
    {
        if(top==-1)
            return -1;
        else
            return arr[top];
    }
}
