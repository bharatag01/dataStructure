/*
use set to avoid duplicate triplets
fix i and consider till n-3 because n-2 and n-1 wil be triplet
  j=i+1 for next number.
  i+j+k=0 , j+k=-i at last this is two sum only
  */

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        int n=nums.length;
        Set<List<Integer>> result = new HashSet<>();
        Arrays.sort(nums);
        for(int i=0;i<n-2;i++)
        {
            int target=-nums[i];
            int j=i+1,k=n-1;
            while(j<k)
            {
            if(nums[j]+nums[k]==target)
            {
                List<Integer> list=new ArrayList<>();
                list.add(nums[i]);
                list.add(nums[j]);
                list.add(nums[k]);
                result.add(list);
                j++;
                k--;
            }
            else if (nums[j]+nums[k]>target)
            {
                k--;
            }
            else
              j++;
             
            }

        }
        return new ArrayList<>(result);
    }

}
