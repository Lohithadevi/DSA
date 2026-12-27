import java.util.*;
class Main
{
  public static void main(String[] args)
  {
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int a[]=new int[n];
    int b[]=new int[n];
    for(int i=0;i<n;i++)
    {
      a[i]=sc.nextInt();
    }
    for(int i=0;i<n;i++)
    {
      b[i]=sc.nextInt();
    }
    int s=0;
    int rot=0;
    int ans=0;
    while(rot<=n)
    {
      int st=0;
      int curr=0;
      while((st+s) < n)
      {
       // System.out.println(st+s);
        if(b[st]==a[st+s])
        {
          curr++;
          
        }
        st++;
      }
      int f=0;
      while(st<n)
      {
        
        if(b[st]==a[f])
        {
          curr++;
        }
        st++;
        f++;
        
      }
      ans=Math.max(ans,curr);
      s++;
      rot++;
    }
    System.out.print(ans);
  }
}