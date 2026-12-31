/*build heap

idea 1 - call insert for every elements - nlogn

n node index of last non leaf node is parent of 
last node which is at index n-1.

so last non leaf node index =((n-1)-1)/2=n/2-1
TC- N which is very important proof check scaler video
*/
class Buildheap
{
private void buildheap(int arr[])
{
for(int i=n/2-1;i>=0;i--)
{
  heapify(arr,i);
}
}
private void heapify(int arr[],int i) {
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

