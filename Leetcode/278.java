/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        long r=1;
        long l=n;
        int ans=0;
        while(r<=l)
        {
            long m=(r+l);
            m=(m/2);
            if(isBadVersion((int)m))
            {
                ans=(int)m;
                l=m-1;
            }
            else
            {
                r=m+1;
            }
            
        }
        return ans;
    }
}