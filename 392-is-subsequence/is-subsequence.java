class Solution {
    public boolean isSubsequence(String s, String t) {
        int n = 0;
        for(int i = 0; i < t.length(); i++){
            if(n == s.length()) return true;
            if(t.charAt(i) == s.charAt(n)){
                n++;
            }
        }
        return n == s.length();
    }
}