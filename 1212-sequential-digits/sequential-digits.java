class Solution {
    public List<Integer> sequentialDigits(int low, int high) {
        String s="123456789";
        List<Integer> il=new ArrayList<>();
        for(int l=2;l<=9;l++)
        {
            for(int i=0;i+l<=9;i++)
            {
                String o=s.substring(i,i+l);
                int a=Integer.parseInt(o);
                if(a>=low && a<=high)
                {
                    il.add(a);
                }
            }
        }
        return il;

    }
}