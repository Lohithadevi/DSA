class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        int t;
         char c;
        for(int i=0;i<s.length();i++)
        {
            c=s.charAt(i);
            if(i%2==0)
            {
                sb.append(c);
            }
            else
            {
                t=s.charAt(i-1);
                t+=Integer.parseInt(""+c);
                sb.append((char)(t));
            }
        }
        return sb.toString();
    }
}