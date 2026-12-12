class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int max = 0;
        int n = nums.length;
        for(int i = 0; i < n; i++){
            set.add(nums[i]);
        }
        for (int num : set){
            int count = 0;
            if(!set.contains(num-1)){
                int j = 0;
                while(set.contains(num+j)){
                    j++;
                    count++;
                }
            }
            max = Math.max(max, count);
        }

        return max;
    }
}