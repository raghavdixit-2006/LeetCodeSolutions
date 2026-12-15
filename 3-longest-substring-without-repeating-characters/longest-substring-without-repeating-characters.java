class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        if(s.length() == 0) return 0;
        HashSet<Character> set = new HashSet<>();
        int left = 0;
        int len = 0;
        for(int i = 0; i < n; i++){
            while(set.contains(s.charAt(i))){
                set.remove(s.charAt(left));
                left++;
            }
            set.add(s.charAt(i));
            len = Math.max(len, i-left);
        }
        return len+1;
    }
    
}