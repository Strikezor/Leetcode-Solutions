class Solution {
    public long maxProduct(int[] nums) {
        int[] top2 = topTwoAbs(nums);
        long res = (long) top2[0] * top2[1] * 100_000L;
        return res;
    }

    public int[] topTwoAbs(int[] nums) {
        long first = Long.MIN_VALUE;
        long second = Long.MIN_VALUE;

        for (int num : nums) {
            long absVal = Math.abs((long) num);

            if (absVal > first) {
                second = first;
                first = absVal;
            } else if (absVal > second) {
                second = absVal;
            }
        }

        return new int[] { (int) first, (int) second };
    }
}