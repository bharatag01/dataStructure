/*
idea 1 - do sorting and check the consective eleent size 
  idea 2 - consider every elemnt as starting point, if x-1 is present in set then why iterate on x otherwise it wil be N*N
  similarly if duplicate lemnet is present then also it wll be n*N so we need to iterate on set elements.
  */

class Solution {
    public int longestConsecutive(int[] nums) {

        int ans=0;
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<nums.length;i++)
        {
            set.add(nums[i]);
        }

        for(Integer num:set)
        {
           int sequence=1;
          if(!set.contains(num-1)) 
          {
            int y=num+1;
            while(set.contains(y))
            {
                y++;
                sequence++;
            }
          }
          ans=Math.max(ans,sequence);
        }     
       return ans;
    }
}
