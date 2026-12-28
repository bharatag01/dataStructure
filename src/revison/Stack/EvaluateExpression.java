public class Solution {
    public int evalRPN(ArrayList<String> A) {

        Stack<String> st=new Stack();
        HashSet<String> hs=new HashSet();
        hs.add("+");hs.add("-");hs.add("*");hs.add("/");
        for(int i=0;i<A.size();i++)
        {
            if(hs.contains(A.get(i)))
              { 
                 int z=Integer.MIN_VALUE;
                 int x=Integer.parseInt(st.pop());
                 int y=Integer.parseInt(st.pop());
                 if(A.get(i).equals("+"))
                 z=x+y;
                 if(A.get(i).equals("-"))
                 z=y-x;
                 if(A.get(i).equals("*"))
                 z=x*y;
                 if(A.get(i).equals("/"))
                 z=y/x;
                 st.push(String.valueOf(z));
              }
              else
              {
                   st.push(A.get(i));
              }
        }

        return Integer.parseInt(st.pop());        
    }
}
