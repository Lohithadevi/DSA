class Solution {
    public int secondHighest(String s) {
    int arr[]=new int[10];
      for(int i=0;i<s.length();i++)
      {
        int c=s.charAt(i);
        if(c>=97 && c<=122) continue;
        int n=s.charAt(i)-'0';
        arr[n]=1;
      }
      int f=0;
      for(int i=9;i>=0;i--)
      {
        if(arr[i]==1)
        {
            if(f==1) return i;
            f=1;
        }
      }
      return -1;
    }
}