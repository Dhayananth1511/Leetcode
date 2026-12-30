class Solution {
    public int findShortestCycle(int n, int[][] edges) {
          List<List<Integer>> adj=new ArrayList<>();
          for(int i=0;i<n;i++)
          {
            adj.add(new ArrayList<>());
          }
          for(int e[]:edges)
          {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
          }
          int min=Integer.MAX_VALUE;
          for(int k=0;k<n;k++)
          {
                int dist[]=new int[n];
                 Arrays.fill(dist,-1); 
                int par[]=new int[n];
                 Arrays.fill(par,-1); 
    
                Queue<Integer> q=new LinkedList<>();
    
                q.add(k);
                dist[k]=0;
    
                while(!q.isEmpty())
                {
                  int a=q.poll();
                  for(int i:adj.get(a))
                  {
                      if(dist[i]==-1) 
                      {
                          q.offer(i);
                          dist[i]=dist[a]+1;   
                          par[i]=a;
                      }
                      else if( par[a]!=i)
                      {
                        min=Math.min(min,dist[i]+dist[a]+1);

                      }
                    if(min==3) return 3;
                      
                  }
                }
          }
          return min!=Integer.MAX_VALUE ? min : -1;
    }
}