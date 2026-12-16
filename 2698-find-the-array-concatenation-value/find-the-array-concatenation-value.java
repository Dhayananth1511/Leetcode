class Solution {
    public long findTheArrayConcVal(int[] nums) {
        
        int left = 0;
        int right = nums.length - 1;

        long sum = 0;

        while(left < right){

            int digits = 1;
            int num = nums[right];

            while(num != 0){
                digits *= 10;
                num /= 10;
            }

            sum += (nums[left] * digits) + nums[right];

            left++;
            right--;
        }

        if(nums.length % 2 != 0){
            sum += nums[left];
        }

        return sum;
    }
}