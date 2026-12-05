class Solution {
    public int firstMissingPositive(int[] nums) {
        Arrays.sort(nums);
        int it = 1;
        for(int i : nums){
            if(i == it){
                it++;
            }
        }
        return it;
    }
}