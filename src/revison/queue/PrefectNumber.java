/*
prefect number 11 22 1111 1221 2112 2222 111111 
  so will put half in queue and half is reverse that we can find 
  */

public class Solution {
    public String solve(int A) {

        Queue<String> queue=new LinkedList();
        int count=2;
        if(A==1) return "11";
        if(A==2) return "22";
        queue.add("1");
        queue.add("2");

        String ans=null;
        

        while(true)
        {
            String num=queue.remove();
            queue.add(num+"1");
            count++;
            if(count==A) 
            {
             ans=num+"1";
             break;
            }
            queue.add(num+"2");
            count++;
            if(count==A) 
            {
             ans=num+"2";  
             break;
            }

        }
        StringBuilder result=new StringBuilder(ans);
        String finalAns=result.reverse().toString();

        return ans+finalAns;
    }
}
