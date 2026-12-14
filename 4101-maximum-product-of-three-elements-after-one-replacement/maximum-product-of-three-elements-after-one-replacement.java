class Solution {
    public long maxProduct(int[] nums) {
        
        int zeros = 0;
        long max1 = 0;
        long max2 = 0;

        for(int num : nums){

            int n = Math.abs(num);

            if(max1 < n){
                max2 = max1;
                max1 = n;
            }
            else if(max2 < n){
                max2 = n;
            }  
        }

        long res = max1 * max2 * 100000;
        return max1 == 0 || max2 == 0 ? 0 : res;
    }
}