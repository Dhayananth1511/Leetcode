// class Solution {
//     public int maximumCount(int[] nums) {
//         int ans=-1;
//         int l=0;
//         int r=nums.length-1;
//         int n=nums.length;
//         //negative
//         while(l<=r)
//         {
//             int mid=l+(r-l)/2;
//             if(nums[mid]<0)
//             {
//                 ans=mid;
//                 l=mid+1;
//             }
//             else
//             r=mid-1;
//         }
//         int ans1=n;
//         l=0;
//         r=nums.length-1;
//         //Positive
//         while(l<=r)
//         {
//             int mid=l+(r-l)/2;
//             if(nums[mid]>0)
//             {
//                 ans1=mid;
//                 r=mid-1;
//             }
//             else
//             l=mid+1;
//         }
//         System.out.println(ans+" " +ans1);
//         return Math.max(ans+1,n-ans1);
//     }
// }
class Solution {
    public int maximumCount(int[] nums) {

        int low = 0;
        int high = nums.length - 1;

        // Count negative numbers
        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] < 0)
                low = mid + 1;
            else
                high = mid - 1;
        }

        int negative = low;

        low = 0;
        high = nums.length - 1;

        // Count positive numbers
        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] <= 0)
                low = mid + 1;
            else
                high = mid - 1;
        }

        int positive = nums.length - low;

        return Math.max(negative, positive);
    }
}