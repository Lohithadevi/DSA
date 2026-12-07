class Solution {
    public int minimumBuckets(String hamsters) {
        int n=hamsters.length();
        int arr[]=new int[n];
        int tot=0;
        int a=0;
        int b=0;
        int f1=0;
        int f2=0;
        for(int i=0;i<n;i++)
        {
            
            char ch=hamsters.charAt(i);
            if(ch=='.') continue;
             a=i-1;
             b=i+1;
             f1=-1;
             f2=-1;
            if(a>=0 && hamsters.charAt(a)=='.')
            {
                f1=1;
                if(arr[a]==1)
                {
                    continue;
                }
                
            }
            if(b<n && hamsters.charAt(b)=='.')
            {
                f2=1;
                tot++;
                arr[b]=1;
                continue;
                
            }
            if(f1==-1 && f2==-1) return -1;
            tot++;
            


        }
        return tot;
    }
}