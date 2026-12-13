/*
 * Problem : Product of Array Except Self (LC 238), no division
 * Pattern : Prefix product in ans[], then suffix product in one variable
 * Time    : O(n)   Space: O(1) extra, excluding output
 * Edge    : null, empty, n=1, zeros, negatives, overflow
 * Mistakes: prefix line used the uninitialised zero (nums[i-1]*prefix[i]);
 *           claimed O(1) space with two O(n) arrays; i<n-1 and j!=i in loop condition
 */

public int[] productExceptSelf(int[] nums)
{
Objects.requireNonNull(nums, "Array must not be null");

int n=nums.length;
int ans[]=new int[n];
  if (n == 0) {
        return ans;
    }
int prefixMul[]=new int[n];
int suffixMul[]=new int[n];

prefixMul[0]=nums[0];
for(int i=1;i<n;i++)
{
prefixMul[i]=prefixMul[i-1]*nums[i];
}
suffixMul[n-1]=nums[n-1];
for(int i=n-2;i>=0;i--)
{
suffixMul[i]=suffixMul[i+1]*nums[i];
}

for(int i=0;i<n;i++)
{
if(i==0)
{
ans[i]=suffixMul[i+1];
}
else if(i==n-1)
ans[i]=prefixMul[n-2];
else
ans[i]=prefixMul[i-1]*suffixMul[i+1];
}
return ans;
}
