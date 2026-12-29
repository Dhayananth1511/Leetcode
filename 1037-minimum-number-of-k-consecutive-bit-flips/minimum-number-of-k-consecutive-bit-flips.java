class Solution {
    //Brute Force
    // public int minKBitFlips(int[] nums, int k) {

    //     int count = 0;
    //     int n = nums.length;

    //     for (int i = 0; i < n; i++) {

    //         if (nums[i] == 0) {

    //             if (i + k > n)
    //                 return -1;

    //             for (int j = i; j < i + k; j++) {
    //                 nums[j] = 1 - nums[j];
    //             }

    //             count++;
    //         }
    //     }

    //     return count;
    // }
    public int minKBitFlips(int[] nums, int k) {
        int c=0;
        Queue<Integer> q =new LinkedList<>();
        int n= nums.length;
        for(int i=0;i<n;i++)
        {
            while(!q.isEmpty() && q.peek()<i)
            {
                q.poll();
            }
            int b=nums[i]^(q.size()%2);
            if(b==0)
            {
                if(i+k>n) return -1;
                q.offer(i+k-1);
                c++;
            }

            }
        
        return c;

    }

}