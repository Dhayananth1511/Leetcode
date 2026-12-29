class Solution {
    public void rotate(int[] nums, int k) {
        k%=nums.length;
        reverse(nums,0,nums.length-1);
        reverse(nums,0,k-1);
        reverse(nums,k,nums.length-1);
    }
    public void reverse(int nums[],int i,int e)
    {
        while (i < e) {
            int t = nums[i];
            nums[i] = nums[e];
            nums[e] = t;

            i++;
            e--;
        }

    }
}