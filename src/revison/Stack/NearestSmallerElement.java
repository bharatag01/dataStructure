 //pop all greater elements 
        //update ans 
        //put in stack
//suppose we have to find nearest greater element then pop all smaller elemnents
// this is for left side , suppose if we have to find for right side then reverse the loop
//for (int i=n-1;i>=0;i--) 

public class Solution {
    public int[] prevSmaller(int[] A) {

       

        Stack<Integer> st=new Stack<>();
        int ans[]=new int[A.length];

        for(int i=0;i<A.length;i++)
        {
            while(!st.isEmpty() && st.peek()>=A[i])
            {
                st.pop();
            }
            if(st.isEmpty())
                ans[i]=-1;
            else 
               ans[i]=st.peek();

            st.push(A[i]);

        }

        return ans;

    }
}
