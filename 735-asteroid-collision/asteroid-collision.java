class Solution {
    public int[] asteroidCollision(int[] as) {
        Stack<Integer> s=new Stack();
        for(int i=0;i<as.length;i++)
        {
            int c=1;
            while(!s.isEmpty() && s.peek()>=0 && as[i]<0  )
            {
                if(Math.abs(s.peek())< Math.abs(as[i]))
                {
                    s.pop();
                }
                else if(!s.isEmpty() && Math.abs(s.peek())== Math.abs(as[i]))
                {
                   s.pop();
                   c=0;
                   break;
                }
                else{
                c=0;break;}

            }
            if(c==1)
                s.push(as[i]);
            

         }
        //  System.out.println(s);
        int ans[]=new int[s.size()];
        for(int i=s.size()-1;i>=0;i--)
        {
            ans[i]=s.pop();
        }
        return ans;
    }
}