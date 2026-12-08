class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total =0;
        long l =0;
        long min = Long.MAX_VALUE;
        long r = 0;
        int ans=0;

        for(int num:nums){
            total+=num;
        }

        for(int i=0; i<n; i++){
            l+=nums[i];
            r= total - l;
           long leftAvg = l / (i + 1);
        long rightAvg = (i == n - 1) ? 0 : r / (n - i - 1);
        long diff = Math.abs(leftAvg - rightAvg);
           if(diff<min){
            min = diff;
            ans=i;
           }
        }
        return ans;
    }
}