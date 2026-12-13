public int kadaneAlgo(int arr[])
{
Objects.requireNonNull(arr, "Array must not be null");
int ans=Integer.MIN_VALUE;
int sum=0;
int n=arr.length;
for(int i=0;i<n;i++)
{
sum=sum+arr[i];
ans=Math.max(sum,ans);
if(sum<0)
sum=0;
}
return ans;
}
