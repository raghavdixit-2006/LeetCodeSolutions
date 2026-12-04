class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> permute(int[] nums) {
        int len = nums.length;
        boolean[] used = new boolean[len];
        backtrack(0, nums, len, used, new ArrayList<>());
        return ans;
    }


    private void backtrack(int idx, int[] nums, int len,boolean[] used, List<Integer> list){
        if(list.size() == len){
            ans.add(new ArrayList<>(list));
            return;
        }
        
        for(int i = 0; i < len; i++){
            
            if(used[i] == true){
                continue;
            }
            else{
                list.add(nums[i]);
                used[i] = true;
            }
            backtrack(idx, nums, len,used, list);
            list.remove(list.size()-1);
            used[i] = false;
        }
        
    }
}