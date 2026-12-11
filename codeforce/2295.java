class Solution {
    public int[] arrayChange(int[] arr, int[][] operations) {
        
        int hold[]=new int[1000001];
        for(int i=0;i<arr.length;i++)
        {
            hold[arr[i]]=i;
        }
        for(int i=0;i<operations.length;i++)
        {
            int id=operations[i][0];
            int to=operations[i][1];
            int idex=hold[id];
            arr[idex]=to;
            hold[id]=0;
            hold[to]=idex;
        }
        return arr;

    }
}