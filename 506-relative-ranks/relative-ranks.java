class Solution {
    public String[] findRelativeRanks(int[] score) {
        int n=score.length;
        int cp[]=Arrays.copyOf(score, n);
        
        Arrays.sort(cp);

        Map<Integer,String> mp=new HashMap<>();

        if(n>=1) mp.put(cp[n-1],"Gold Medal");
        if(n>=2) mp.put(cp[n-2],"Silver Medal");
        if(n>=3) mp.put(cp[n-3],"Bronze Medal");

        for(int i=n-4;i>=0;i--)
        {
            mp.put(cp[i],""+(n-i));
        }

        String a[]=new String[n];

        for(int i=0;i<n;i++)
        {
            a[i]=mp.get(score[i]);
        }
        return a;

    }
}