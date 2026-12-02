import java.util.*;
public class Main
{
  public static void main(String[] args)
  {
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int idex=0;
    int start=sc.nextInt();
    int p1=-1;
    int p2=-1;
    for(int i=1;i<n;i++)
    {
      int curr=sc.nextInt();
      if(start!=curr)
      {
        p2=i;
        fun(n,p1,p2,idex);
        p1=i-1;
        idex=i;
        p2=-1;
        start=curr;
      }
    }
      p2=n;
    fun(n,p1,p2,idex);
  }
  public static void fun(int n,int p1,int p2,int idex)
  {
      int ans=0;
    for(int i=idex;i<p2;i++)
    {
        
        if(p1==-1)
        {
            ans=p2-i;
        }
        else if(p2==n)
        {
            ans=i-p1;
        }
        else
        {
            ans=Math.min(p2-i,i-p1);
        }
      
      System.out.print(ans+" ");
    }
  }
}