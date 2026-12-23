class Solution {
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        int dist[][]=new int[n][n];
        for(int i=0;i<n;i++)
        {
            Arrays.fill(dist[i],(int)1e8);
            dist[i][i]=0;
        }
        for(int e[]:edges)
        {
            int u=e[0];
            int v=e[1];
            int wt=e[2];
            dist[u][v]=wt;
            dist[v][u]=wt;
        }

        for(int k=0;k<n;k++)
        {
            for(int i=0;i<n;i++)
            {
                if(dist[i][k]>distanceThreshold)  continue;
                for(int j=0;j<n;j++)
                {
                    if(dist[k][j]>distanceThreshold)  continue;
                    int newd=dist[i][k]+dist[k][j];
                    if(dist[i][j]>newd && newd<=distanceThreshold)
                    {
                        dist[i][j]=newd;
                    }
                }
            }
        }
        int c=0;
        int nei=n;
        for(int i=n-1;i>=0;i--)
        {
            int l=0;
            for(int j=0;j<n;j++)
            {
                if(dist[i][j]<=distanceThreshold && i!=j) l++;

                if(l>nei) break;
            }
            if(l<nei)
            {
                c=i;
                nei=l;
            }
        }
        return c;
    }
}