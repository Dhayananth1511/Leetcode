class Solution {
    public void r(int i,int sum,int t,int c[],ArrayList<Integer> curr,List<List<Integer>> ans )
    {
        if(sum==t) 
        {
            ans.add(new ArrayList<>(curr));
            return;
        }
        if(i>=c.length) return ;
        
        if(sum>t) 
        {
            return ;      
        }

        // Choice 1: Include current element
        curr.add(c[i]);

        r(i, sum + c[i], t, c, curr, ans);

        // Backtracking: Remove current element
        curr.remove(curr.size() - 1);

        // Choice 2: Exclude current element
        r(i + 1, sum, t, c, curr, ans);
    }
    
    public List<List<Integer>> combinationSum(int[] c, int t) {
        List<List<Integer>> ans=new ArrayList<>();
        ArrayList<Integer> curr=new ArrayList<>();
        int sum=0;
        int i=0;
        r(i,sum,t,c,curr,ans);
        return ans;
    }
}  