class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int tot=0;
        int arr[]=new int[26];
        for(int i=0;i<chars.length();i++)
        {
            int curr=chars.charAt(i)-97;
            arr[curr]=limits[i];
        }
  
        for(int i=0;i<word.length();i++)
        {
            int curr=word.charAt(i)-97;
            int res=arr[curr];
            if(res==0) continue;
            tot++;
            arr[curr]--;
        }
        return tot;
    }
}