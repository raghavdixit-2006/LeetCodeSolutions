class Solution {
    public List<Boolean> checkArithmeticSubarrays(int[] nums, int[] l, int[] r) {
        List<Boolean> list = new ArrayList<>();
        for(int i = 0; i < l.length; i++){
            int size = r[i]-l[i]+1;
            int[] arr = new int[size];
            for(int j = 0; j < size; j++){
                arr[j] = nums[l[i]+j];
            }
            Arrays.sort(arr);
            int diff = arr[1]-arr[0];
            boolean ans = true;
            for(int j = 0; j < size-1; j++){
                if(arr[j+1]-arr[j] != diff){
                    ans = false;
                }
            }
            list.add(ans);
        }
        return list;
    }
}