class Solution {
    public static  int findParent(int node,int []parent)
    {
        if(parent[node]==node) return node;
        return parent[node]=findParent(parent[node],parent);
    }
    public static void union(int u,int v,int [] parent,int [] rank)
    {
        int pu=findParent(u,parent);
        int pv=findParent(v,parent);
        if(rank[pu]<rank[pv])
        {
            parent[pu]=pv;
            
        }
        else if(rank[pu]>rank[pv])
        {
            parent[pv]=pu;
        }
        else
        {
            parent[pv]=pu;
            rank[pu]++;
        }
    }
    public int makeConnected(int n, int[][] connections) {
          int rank[]=new int[n];
          int parent[]=new int[n];
          for(int i=0;i<n;i++)
          {
            parent[i]=i;
          }
          int extra=0;
          for(int e[] : connections)
          {
            int pu=findParent(e[0],parent);
            int pv=findParent(e[1],parent);
            if(pu==pv) extra++;
            else
            {
                union(pu,pv,parent,rank);
            }
          }
          int c=0;
          for(int i=0;i<n;i++)
          {
            if(parent[i]==i) c++;

          }
          if(extra >= c-1) return c-1;

           
          return -1;
          }
}