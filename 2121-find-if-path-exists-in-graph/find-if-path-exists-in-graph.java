class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        if(source==destination )return true;
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            adj.add(new ArrayList<>());
        }
        for(int e[]:edges)
        {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);

        }

        boolean v[]=new boolean[n];
        Queue<Integer> q=new LinkedList<>();
        v[source]=true;
        q.add(source);

        while(!q.isEmpty())
        {
            int no=q.poll();
            if(no==destination)
            return true;

            for(int ne:adj.get(no))
            {
                if(!v[ne])
                {
                    v[ne]=true;
                    q.add(ne);
                    if(ne==destination)
                    {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}