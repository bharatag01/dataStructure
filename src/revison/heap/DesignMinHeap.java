/*
insert method
children index = 2*i+1, 2*i+2 
parent index =(i-1)/2
idea is insert at last index and then do the heapify -keep swapping till parent if heap porperty not maintain
*/

public class DesignMinHeap
{
	private int arr[];
	private int size;
	public DesignMinHeap(int capacity) {
        arr = new int[capacity];
    }

	//will add the element at last of array
	and swap it with parent till root */
	public boolean insert(int x)
	{
		if(size==arr.length)
			return false;
		//add at end in array
		arr[size]=x;
		int i=size;
		size++;
		while(i>0)
		{
			int parent=(i-1)/2;
			if(arr[parent]>arr[i])
			{
				int temp=arr[parent];
				arr[parent]=arr[i];
				arr[i]=temp;
				i=parent;
			}
			else
				break;
		}
		return true;
	}
}
