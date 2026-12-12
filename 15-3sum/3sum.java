class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;
        Arrays.sort(nums);
        for(int i = 0; i < n-2; i++){
            if(i > 0 && nums[i] == nums[i-1]){
                continue;
            }
            int k = i+1;
            int l = n-1;
            while(k < l){
                int sum = nums[i]+nums[k]+nums[l];
                if(sum == 0){
                    List<Integer> list = new ArrayList<>();
                    list.add(nums[i]);
                    list.add(nums[k]);
                    list.add(nums[l]);
                    ans.add(list);
                    k++;
                    l--;
                    while(k < l && nums[k] == nums[k-1]){
                        k++;
                    }
                    while(k < l && nums[l] == nums[l+1]){
                        l--;
                    }
                }
                else if(sum < 0){
                    k++;
                }
                else if(sum > 0){
                    l--;
                }
                
            }
        }
        return ans;
    }
}