class Solution {
    public int rotatedDigits(int n) {
        int s = 0 ;
        for(int i = 1 ; i <= n ; i++)
        {
            boolean flag = true ;
            if(!(i % 10 == 3 || i % 10 == 4 || i % 10 == 7))
            {
                int sum = 0 ;
                int ten = 1 ;
                int t = i ;
                while(t != 0)
                {
                    int q = t % 10 ;
                    if(q == 3|| q == 4 || q == 7) 
                    {
                        flag = false ;
                        break ;
                    }
                    if(q == 2) q = 5 ;
                    else if(q == 5) q = 2 ;
                    if(q == 6) q = 9 ;
                    else if(q == 9) q = 6 ;
                    sum += (q * ten) ;
                    ten *= 10 ;
                    t = t / 10;
                }
                if(flag && sum != i) s++ ;
            }
        }
        return s ;
    }
}