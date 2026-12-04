class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> combinationSum(int[] nums, int t) {
        int len = nums.length;
        backtrack(0, nums, t, len, new ArrayList<>(), 0);
        return ans;
    }

    private void backtrack(int idx, int[] nums, int t, int len, List<Integer> list, int sum){
        if(sum == t){
            ans.add(new ArrayList<>(list));
            return;
        }
        if(sum > t){
            return;
        }

        for(int i = idx; i < len; i++){
            list.add(nums[i]);
            sum+=nums[i];

            backtrack(i, nums, t, len, list, sum);
            
            list.remove(list.size()-1);
            sum-=nums[i];
        }
    }
}