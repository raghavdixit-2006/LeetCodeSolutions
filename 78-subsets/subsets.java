class Solution {
    List<List<Integer>> ans = new ArrayList<>();

    public List<List<Integer>> subsets(int[] nums) {
        backtrack(nums, 0, new ArrayList<>());
        return ans;
    }

    private void backtrack(int[] nums, int idx, List<Integer> list){
        if(idx == nums.length){
            List<Integer> temp = new ArrayList<>(list); 
            ans.add(temp);
            return;
        }
        list.add(nums[idx]);
        backtrack(nums, idx+1, list);
        list.remove(list.size()-1);
        backtrack(nums, idx+1, list);
    }
}