
/* hint -if all heights are of same height
discard the smallest one
because you have consider the
best case for smaller one */
class Solution {
    public int maxArea(int[] height) {

int n=height.length;
int i=0,j=n-1;
int ans=0;
while(i<j)
{
  ans=Math.max(ans,Math.min(height[i],height[j])*(j-i));
  if(height[i]<height[j])
  {
		i++;
  }
  else
     j--;
}
return ans;
        
    }
}
