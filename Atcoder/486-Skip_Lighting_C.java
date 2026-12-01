import java.util.*;
public class Main{
  public static void main(String[] args)
  {
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int k=sc.nextInt();
    int rem=(n%k);
    int stop=(k-rem)+rem;
    stop=n-stop;
    sc.nextLine();
    String str=sc.nextLine();
    //System.out.print(stop);
    int ans=0;
    for(int i=0;i<stop;i++)
    {
      char curr=str.charAt(i);
      if(curr=='.') continue;
      char next=str.charAt(i+k);
      if(next=='.')
      {
        ans++;
      }
    }
    for(int i=stop;i<n;i++)
    {
       char curr=str.charAt(i);
      if(curr=='.') continue;
      ans++;
    }
    System.out.print(ans);
  }
}