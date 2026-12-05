class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int[] res = new int[2*n];
        for(int i = 0; i<n; i++){
            res[i] = nums[i];
        }
        for(int i = n,j=0; i<n*2 && j<n ;i++,j++){
            res[i] = nums[j];
        }
        return res;
    }
}