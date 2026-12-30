/* Using Single queue to create stack 
  TC of push is O(n) 
  in push every time if element is more than 1 than remove n-1 elements and add at rear end 
  so pushed element is latest and at top
  */

class StackBySingleQueue
{
Queue<Integer> queue;

StackBySingleQueue()
{
queue=new LinkedList();
}

public void push(int x)
{
	queue.add(x);
	for(int i=0;i<queue.size()-1;i++)
	{
			queue.add(queue.remove());
	}
}

public int pop()
{
	return queue.remove();
}

public int top()
{
	return queue.peek();
}
}

