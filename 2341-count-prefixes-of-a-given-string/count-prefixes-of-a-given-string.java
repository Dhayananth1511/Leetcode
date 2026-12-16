class Solution {
    public int countPrefixes(String[] words, String s) {
        int c=0;
       for(String a : words)
       {
        if(s.startsWith(a))
        {
            c++;
        }
       } 
       return c;
    }
}