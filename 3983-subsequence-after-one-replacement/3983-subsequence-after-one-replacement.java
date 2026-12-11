class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        if(s.length()>t.length()) return false;
        int i = 0, j = 0, n = s.length();
        for(char ch:t.toCharArray()){
            if(s.charAt(i)==ch) i++;
            i = Math.max(i,j+1);
            if(s.charAt(j)==ch) j++;
            if(i==n || j==n) return true;
        }
        return false;
    }
}