class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        int n = nums.length;
        for(int i = 0; i < n; i++){
            if(map.containsKey(nums[i])){
                map.put(nums[i], map.get(nums[i])+1);
            }
            else {map.put(nums[i], 1);}
        }
        List<Integer> list = new ArrayList<>();
        while(k!=0){
            int max = 0;
            int maxKey = 0;
            for(int key : map.keySet()){
                if(map.get(key) > max){
                    max = map.get(key);
                    maxKey = key;
                }
            }
            map.remove(maxKey);
            list.add(maxKey);
            k--;
        }
        int[] ans = new int[list.size()];
        for(int i = 0; i < list.size(); i++){
            ans[i] = list.get(i);
        }
        return ans;
    }
}