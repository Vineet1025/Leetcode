class Solution {
    public int minimumBuckets(String hamsters) {
        int ans =0;
        int n = hamsters.length();
        for(int i =0; i<n; i++){
            if(hamsters.charAt(i)== 'H'){
                if(i<n-1 && hamsters.charAt(i+1)=='.'){
                    ans+=1;
                    i+=2;
                }else if(i>0 && hamsters.charAt(i-1)=='.'){
                    ans+=1;
                }else {
                    return -1;
                }
            }
        }
        return ans;
    }
}