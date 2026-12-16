class Solution {
    public boolean isSubsequence(String s, String t) {
        int n = t.length();
        int len = 0;
        for(int i = 0; i < n; i++){
            if(s.length()==len) return true;
            if(s.charAt(len) == t.charAt(i)){
                len++;
            }
        }
        return len==s.length();
    }
}