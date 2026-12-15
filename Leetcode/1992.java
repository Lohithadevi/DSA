class Solution {
    public int[][] findFarmland(int[][] land) {
        int m=land.length;
        int n=land[0].length;
        int visit[][]=new int[m][n];
        ArrayList<ArrayList<Integer>> list=new ArrayList<>();
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(land[i][j]==0 || visit[i][j]==1) continue;
                visit[i][j]=1;
                list.add(fun(i,j,visit,land,m,n));
            }
        }
        int res[][]=new int[list.size()][4];
        for(int k=0;k<list.size();k++)
        {
            ArrayList<Integer> temp=new ArrayList<>(list.get(k));
            for(int i=0;i<4;i++)
            {
                res[k][i]=temp.get(i);
            }
        }
        return res;

    }
    public static ArrayList<Integer> fun(int r, int c ,int[][] visit, int[][] land,int R,int C)
    {
        int row[]={0,0,1,-1};
        int col[]={1,-1,0,0};
        Queue<Integer> a= new LinkedList<>();
        Queue<Integer> b=new LinkedList<>();
        a.add(r);
        b.add(c);
        int pr=0;
        int pc=0;
        ArrayList<Integer> li=new ArrayList<>();
        li.add(r);
        li.add(c);
        while(!a.isEmpty())
        {
            pr=a.poll();
            pc=b.poll();
            for(int i=0;i<4;i++)
            {
                int cr=pr+row[i];
                int cc=pc+col[i];
                if(cr>=R || cr<0 || cc>=C || cc<0 || land[cr][cc]==0 || visit[cr][cc]==1) continue;
                a.add(cr);
                b.add(cc);
                visit[cr][cc]=1;
            }

        }
        li.add(pr);
        li.add(pc);
        return li;
    }
}