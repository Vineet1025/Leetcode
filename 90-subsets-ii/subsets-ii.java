class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
     List<List<Integer>> result = new ArrayList<>();
        if (nums == null || nums.length == 0)  return result;
        List<Integer> cur = new ArrayList<>();
        Arrays.sort(nums);
        backtracking(nums, 0, cur, result);
        return result;
    }
    private void backtracking(int[] nums, int index, List<Integer> cur, List<List<Integer>> result) {
     
            result.add(new ArrayList<>(cur));
     
        for(int i=index; i<nums.length; i++){
            if(i!=index && nums[i]==nums[i-1]){
                continue;
            }
             cur.add(nums[i]);
        backtracking(nums, i + 1, cur, result);
        cur.remove(cur.size() - 1);
        }
       
        
    }
}
