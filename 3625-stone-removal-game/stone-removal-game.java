class Solution {
    public boolean canAliceWin(int n) {
        int a=10;
        boolean al=true;
        while(n>= a)
        {
            n-=a;
            a--;
            al=!al;

        }
        return !al;
    }
}