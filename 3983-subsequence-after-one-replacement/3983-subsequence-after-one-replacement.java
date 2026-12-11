class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        if (n > m) return false;

        int exactLength = 0; 
        int replacedLength = 0; 

        for (int j = 0; j < m; j++) {
            char tc = t.charAt(j);

            if (replacedLength < n && s.charAt(replacedLength) == tc) {
                replacedLength++;
            }
            if (exactLength < n) {
                replacedLength = Math.max(replacedLength, exactLength + 1);
            }

            if (exactLength < n && s.charAt(exactLength) == tc) {
                exactLength++;
            }
        }

        return replacedLength == n;
    }
}