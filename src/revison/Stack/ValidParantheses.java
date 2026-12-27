/*
case 1 : more opening bracket
  case 2 : more closing bracket
    case 3: mismatch 
      in all cases it is false
  */

public class Solution {
    public int solve(String A) {

    char ch[]=A.toCharArray();
	int n=ch.length;
	HashMap<Character,Character> map=new HashMap<>();
	map.put(']','[');
	map.put(')','(');
	map.put('}','{');
	Stack<Character> st=new Stack<>();

		for(int i=0;i<n;i++)
		{
			if(ch[i]=='(' || ch[i]=='[' || ch[i]=='{')
			{
			st.push(ch[i]);
			}
			else
			 {	
				//more closing bracket and mismatch
				if(st.isEmpty() || st.peek()!=map.get(ch[i]))
				{
				 return 0;
				}
				else
				 st.pop();
			 }
		}
	if(st.isEmpty())// more opening bracket
      return 1;
      else
      return 0;
    }
}
