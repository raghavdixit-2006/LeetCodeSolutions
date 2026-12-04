class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> combine(int n, int k) {
        
        backtrack(1,n,k,new ArrayList<>());
        
        return ans;
    }

    private void backtrack(int idx, int n, int k, List<Integer> list){
        if(list.size() == k){
            ans.add(new ArrayList<>(list));
            return;
        }
        for(int i = idx; i <= n; i++){
            list.add(i);
            backtrack(i+1, n, k, list);
            list.remove(list.size()-1);
        }
    }
}