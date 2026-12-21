  /*
consider the array is already sorted and no duplicates
  TC- N , SC-1
  for sorted array we need to use hashmap approach
  */

public int twoSum(int nums[],int k)
{
int n=nums.length;
int pair=0;
int i=0,j=n-1;
while(i<j)
{
	if(nums[i]+nums[j]<k)
	{
	  i++;
	}
	else if (nums[i]+nums[j]>k)
	{
		j--;
	}
	else
	{
		i++;
		j--;
		pair+=1;
	}
}

return pair;

}
