/*will swap the first and last elemnt in array
	need to remove first because we want getMin
	and root element is always small and swap with 
	last because removal of last elemnet is TC-1
	and after that do heapify -maintain heap order 
  TC- Log N 
	*/

public class DesignMinHeap {

    private int[] arr;
    private int size = 0;                       // number of elements currently in the heap

    public DesignMinHeap(int capacity) {
        arr = new int[capacity];
    }

public int delete() {
    if (size == 0) {
        throw new IllegalStateException("Heap is empty");
    }
    int min = arr[0];
    arr[0] = arr[size - 1];       // move the last element to the root
    size--;
    heapify(0);                   // move it down to its place
    return min;
}

private void heapify(int i) {
    while (2 * i + 1 < size) {                          // while a left child exists
        int left = 2 * i + 1;
        int right = 2 * i + 2;
        int smallest = i;

        if (arr[left] < arr[smallest]) {
            smallest = left;
        }
        if (right < size && arr[right] < arr[smallest]) {   // right child may not exist
            smallest = right;
        }

        if (smallest == i) {
            break;                                      // heap property holds
        }

        int temp = arr[i];
        arr[i] = arr[smallest];
        arr[smallest] = temp;
        i = smallest;                                   // continue from the child's position
    }
}

}
