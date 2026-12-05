class Solution {
    public int[] findErrorNums(int[] nums) {
        int[] res = new int[2];
        int[] mp = new int[nums.length+1];

        for(int it : nums) mp[it]++;
        for (int i = 1; i<mp.length; i++) {
            if(mp[i]==2) res[0] = i;
            if(mp[i]==0) res[1] = i;
        }
        return res;
    }
}