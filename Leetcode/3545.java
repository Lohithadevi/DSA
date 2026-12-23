class Solution {
    public int minDeletion(String s, int k) {
        int arr[]=new int[26];
        int fres=0;
        for(int i =0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            int idex=ch-97;
            if(arr[idex]==0) 
            {
                fres++;
            }
            arr[idex]++;
        }
       
        Arrays.sort(arr);
        int tot=0;
        
        for(int i=0;i<26;i++)
        {
            if(fres<=k) break;
            int hold=arr[i];
            if(hold==0) continue;
            tot+=hold;
            fres--;
        }
        
        return tot;
    }
}