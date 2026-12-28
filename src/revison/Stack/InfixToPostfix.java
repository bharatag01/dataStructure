 // push a-z in stack
           // if operatr is there put in stack but check if highher precedence oprator
           //is present then pop it 
           // insert opening brancket
           //once closing bracket comes pop everything ntil openning bracket will not comes
           //brackets not will in answer

public class Solution {
    public String solve(String A) {

        StringBuilder ans =new StringBuilder();
        Stack<Character> st=new Stack();
        HashSet<Character> set=new HashSet();
        set.add('^');set.add('/');set.add('*');
        set.add('+');set.add('-');

        for(int i=0;i<A.length();i++)

        {
            char ch=A.charAt(i);
          
            if(ch>='a' && ch <='z')
            {
                ans.append(ch);
            }
           else if (set.contains(ch))
           {
               while(!st.isEmpty() && prec(ch) <=prec(st.peek()))
               {
                ans.append(st.pop());
               }
            st.push(ch);

           }
           else if (A.charAt(i)=='(')
           {
               st.push(A.charAt(i));
           }
           else
           {
               while(!st.isEmpty() && st.peek()!='(')
               {
                   ans.append(st.pop());
               }
               st.pop();
           }

        }

        while(!st.isEmpty())
        {
            ans.append(st.pop());
        }

        return ans.toString();
    }

    public int prec(char c) {
        if (c == '^')
            return 3;
        else if (c == '*' || c == '/')
            return 2;
        else if (c == '+' || c == '-')
            return 1;
        else
            return -1;
    }
}
