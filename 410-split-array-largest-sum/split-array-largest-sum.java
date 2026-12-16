
class Solution {
    public int splitArray(int[] arr, int k) {

        int l = 0, r = 0;
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            l = Math.max(l, arr[i]);
            r += arr[i];
        }

        int ans = r;

        while (l <= r) {

            int mid = l + (r - l) / 2;

            int count = 1;
            int sum = 0;

            for (int i = 0; i < n; i++) {

                if (sum + arr[i] > mid) {
                    count++;
                    sum = arr[i];
                } 
                else {
                    sum += arr[i];
                }
            }

            if (count <= k) {
                ans = mid;
                r = mid - 1;
            } 
            else {
                l = mid + 1;
            }
        }

        return ans;
    }
}
