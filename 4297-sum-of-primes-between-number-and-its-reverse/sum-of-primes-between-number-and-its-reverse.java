class Solution {
    public  static boolean prime(int n)
    {
        if (n<2) return false;
        for(int i=2;i<=Math.sqrt(n);i++)
        {
            if(n%i==0) return false;
        }
        return true;
    }
    public int sumOfPrimesInRange(int n) {
        int r=0;
        int n1=n;
        while(n1!=0)
        {
            int re=n1%10;
            r=r*10+re;
            n1/=10;
        }
        int min=Math.min(n,r);
        int max=Math.max(n,r);
        System.out.println(min+" "+max); 
        n1=0;
        for(int i=min;i<=max;i++)
        {
            n1+= prime(i) ? i : 0;
        }
        return n1;
    }
}