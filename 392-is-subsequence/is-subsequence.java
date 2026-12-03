class Solution {
    public boolean isSubsequence(String s, String t) {
        int ans = 0;
        int sLen = s.length();
        int idx = 0;
        for(int i = 0; i < t.length(); i++){
            if(idx == sLen){
                if(ans == sLen) return true;
                else return false;
            }
            if(t.charAt(i) == s.charAt(idx)){
                ans++;
                idx++;
            }
        }
        return idx == sLen;
    }
}