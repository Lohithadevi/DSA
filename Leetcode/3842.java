class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> res=new ArrayList<>();
        int arr[]=new int[101];
        for(int i=0;i<bulbs.size();i++)
        {
            int curr=bulbs.get(i);
            if(arr[curr]==1)
            {
                arr[curr]=0;
            }
            else
            {
                arr[curr]=1;
            }
        }
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==1)
            {
                res.add(i);
            }
        }
        return res;
    }
}