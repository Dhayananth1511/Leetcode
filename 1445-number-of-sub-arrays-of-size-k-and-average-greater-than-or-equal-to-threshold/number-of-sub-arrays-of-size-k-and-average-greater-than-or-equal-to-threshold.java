class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int s=0;
        int l=0;
        int c=0;
        int avg=0;
        for(int r=0;r<arr.length;r++)
        {
            s+=arr[r];
            if(r-l+1==k)
            {
                avg=s/k;
                if(avg>=threshold) c++;
                s-=arr[l];
                l++;
            }
            
        }
        return c;
    }
}