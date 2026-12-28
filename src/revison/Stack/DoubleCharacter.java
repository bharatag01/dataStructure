public class Solution {
    public String solve(String A) {

        Stack<Character> st=new Stack();
        char ch[]=A.toCharArray();
  
 for(int i=0;i<ch.length;i++)
  {
    if(!st.isEmpty() && st.peek()==ch[i])
    {
        st.pop();
    }
    else
    st.push(ch[i]);
  }
  StringBuilder ans=new StringBuilder();
   while(!st.isEmpty())
  {
    ans.append(st.pop());
  }
  
  return ans.reverse().toString();
    }
}
