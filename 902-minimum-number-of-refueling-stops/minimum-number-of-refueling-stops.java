class Solution {
    public int minRefuelStops(int t, int sf, int[][] st) {
        int c=0;
        int n=st.length;
        int i=0;
        PriorityQueue<Integer> q=new PriorityQueue<>(Collections.reverseOrder());
        while(t>sf){

        
            while(i<n && st[i][0]<=sf)
            {
                q.offer(st[i][1]);
                i++;
            }

            if(q.isEmpty()) return -1;

            
            sf+=q.poll();
            c++;
        }

        return c;
    }

    
}