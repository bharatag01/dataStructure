/*
consider array is soretd and no duplicates
  TC- N and SC-1
  */

public int differencePair(int nums[],int k)
{
int n=nums.length;
int i=0,j=1,pair=0;

while(j<n)
{
int diff=nums[j]-nums[i];
if(diff==k)
{
  pair++;
  i++;
  j++;
}
else if(diff<k)
{
	j++;
}
else
{
	i++;
	if(i==j) j++;
}
}
return pair;
}
