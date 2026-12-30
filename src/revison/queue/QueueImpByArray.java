package queue;

//enqueue method
//dequeue method
// top method which return front element
// queue means FIFO
// will take two pointers front and rear
//front - index where element is removed
//rear-  index where element is inserted

public class QueueImpByArray {


    private final int arr[];

    private int size=0;
    private int front=-1;
    private int rear=-1;
    private final int n;

    public QueueImpByArray(int capacity) {
        arr = new int[capacity];
        n = capacity;
    }

    public int top()
    {
        if(size==0)
        {
            throw new IllegalStateException("Queue is empty");
        }
        else
            return arr[(front+1)%n];
    }

    public boolean enqueue(int x)
    {
        //queue is full
        if(size==n)
        {
            return false;
        }
        else
        {
            rear=(rear+1)%n;
            arr[rear]=x;
            size++;
            return true;
        }

    }

    public int dequeue()
    {
        //queue is empty
        if(size==0)
        {
            throw new IllegalStateException("Queue is empty");
        }
        else
        {
            front=(front+1)%n;
            size--;
            return arr[front];
        }

    }

}
