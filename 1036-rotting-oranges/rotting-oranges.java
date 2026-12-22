class Solution {
   
    public int orangesRotting(int[][] grid) {
        int cnt=0;
       
        int vis[][]=new int[grid.length][grid[0].length];
        Queue<ArrayList<Integer>> q=new LinkedList<>();

        for(int i=0;i<grid.length;i++)
        {
            for(int j=0;j<grid[0].length;j++)
            {
                if(grid[i][j]==2)
                {

                q.offer(new ArrayList<>(List.of(i,j)));
                vis[i][j]=1;
                }
                if(grid[i][j]==1) cnt++;
            }
        }
        int dr[]=new int[]{0,1,-1,0};
        int dc[]=new int[]{1,0,0,-1};
        int ans=0;
        while(!q.isEmpty())
        {
            int s=q.size();
            Boolean changed=false;
            for(int l=0;l<s;l++)
            {
                int a=q.peek().get(0);
                int b=q.poll().get(1);
                for(int h=0;h<4;h++)
                {
                    int dro=a+dr[h];
                    int dco=b+dc[h];
                 if(!(dro<0 || dco<0 || dro>=grid.length || dco>=grid[0].length || grid[dro][dco]==0 || grid[dro][dco]==2  || vis[dro][dco]==1 ))
                {
                    q.offer(new ArrayList<>(List.of(dro,dco)));
                    cnt--;
                    vis[dro][dco]=1;
                    changed=true;
                }
                }
            }
            if(changed) ans++;
        }
        if(cnt!=0) return -1;
        
        return ans;
    }
    
}