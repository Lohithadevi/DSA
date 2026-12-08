import java.util.*;
public class Main
    {
        public static void main(String[] args)
        {
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            
            for(int i=0;i<n;i++)
                {
                    int t=sc.nextInt();
                    int j=sc.nextInt();
                    String ans;
                    int f=0;
                    if(j%2==1)
                    {
                        f=1;
                    }
                    int half=j/2;
                    
                    int min=half+(half*2);
                    int max=(half*3)+(min-half);

                    if(f==1)
                    {
                        min++;
                        max+=3;
                    }
                    if(t>=min && t<=max)
                    {
                        ans="YES";
                    }
                    else
                    {
                        ans="NO";
                    }
                    System.out.println(ans);
                }
        }
    }