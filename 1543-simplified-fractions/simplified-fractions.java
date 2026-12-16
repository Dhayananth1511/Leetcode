
class Solution {
    public static int findGCD(int a, int b) {
        if (b == 0) {
            return Math.abs(a); 
        }
        return findGCD(b, a % b);
    }
    public List<String> simplifiedFractions(int n) {
        List<String> arr = new ArrayList<>();
        for(int i = 1 ; i < n ; i++)
        {
            for(int j = i+1 ; j <= n ; j++)
            {
                if(findGCD(i, j) == 1)
                {
                    arr.add("" + i + "/" + j) ;
                }
            }
        }
        return arr ;
    }
}