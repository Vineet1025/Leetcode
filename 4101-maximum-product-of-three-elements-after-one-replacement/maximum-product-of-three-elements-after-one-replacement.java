class Solution {
    public long maxProduct(int[] nums) {
        long max1 =0;
        long max2 =0;
        long ans =0;
       for(int i=0; i<nums.length; i++){

        int abs = Math.abs(nums[i]);
          if (abs > Math.abs(max1)) {
            max2 = max1; 
            max1 = nums[i];
            } else if (abs > Math.abs(max2)) { 
             max2 = nums[i];
            }
       }
    if((max1<0 && max2>0) || (max1>0 && max2<0)){
         ans = max1*max2*-100000;
     }else{
        ans = max1*max2*100000;
     }

       return ans;
    }
}