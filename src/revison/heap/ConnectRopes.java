/* by default priority queue in java is min heap so add all elemnets first in heap and then 
  poll one by one so it will always give min . TC - N logn
  while (pq.size() > 1) {      // runs n - 1 times: each pass removes 2 elements and adds 1
    int i = pq.poll();       // O(log n)
    int j = pq.poll();       // O(log n)
    pq.add(i + j);           // O(log n)
}
The heap shrinks by one element per pass, so there are n - 1 passes.
Each pass does three heap operations, each O(log n).
Total for the loop: (n - 1) × O(log n) = O(n log n).
 SC- N  */

public class Solution {
    public int solve(int[] A) {

        int ans =0;
        PriorityQueue<Integer> pq=new PriorityQueue();

        for(int i=0;i<A.length;i++)
        {
            pq.add(A[i]); 
        }

        while(pq.size()>1)
        {
           int i= pq.poll();
           int j=pq.poll();
           int k=i+j;
           pq.add(k);
           ans+=k;
        }

        return ans;
    }
}
