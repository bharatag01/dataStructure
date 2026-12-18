

public int firstMissingInteger(int arr[])
{
int n=arr.length;
for(int i=0;i<n;i++)
{

while(arr[i]>0 && arr[i]<=n && arr[i]!=i+1)
{
int val=arr[i];
if(arr[val-1]==arr[i]) break;
int temp=arr[val-1];
arr[val-1]=arr[i];
arr[i]=temp;
}
}

for(int i=0;i<n;i++)
{
 if(arr[i]!=i+1)
   return i+1;
}
return n+1;
}
