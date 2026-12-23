/* if sum is repeted then it is not happy number , 
  if sum is 1 then it is happy number
  TC- 1 because range 1 <= n <= 231 - 1 and the sum of all the digits of number which gives 2^31-1 is less than 1000 so we need to solve this isn worst case O(999) which is constant
  */

class Solution {
    public boolean isHappy(int n) {
        
        Set<Integer> set=new HashSet<>();
        while(true)
        {
            //calculate sum of square of all numbers
            int sum=0;
            while(n!=0)
            {
            sum+=Math.pow(n%10,2);
            n=n/10;
            }

            if(sum==1) 
            return true;

            if(set.contains(sum))
             return false;
            else
             set.add(sum);
             n=sum;

        }
    }
}
