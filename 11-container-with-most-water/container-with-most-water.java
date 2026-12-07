class Solution {
    public int maxArea(int[] h) {
        int max = 0;
        int left = 0;
        int right = h.length - 1;

        while(left < right){
            max = Math.max(max, (right-left) * Math.min(h[left], h[right]));

            if(h[left] < h[right]){
                left++;
            } else{
                right--;
            }
        }
        return max;
    }
}