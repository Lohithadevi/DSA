class Solution {
    public int findMirrorException(int[] nums) {
        int hold[]=new int[101];
        for(int i=0;i<nums.length;i++)
        {
            hold[nums[i]]=1;
        }
        for(int i=0;i<nums.length;i++)
        {
            int curr=nums[i];
            int temp=0;
            while(curr!=0)
            {
                int r=curr%10;
                temp=temp*10+r;
                curr=curr/10;
            }
            if(hold[temp]==0)
            {
                return nums[i];
            }
        }
        return -1;
    }
    
}