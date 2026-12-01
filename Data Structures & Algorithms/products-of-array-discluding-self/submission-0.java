class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] preMulti = new int[nums.length];
        preMulti[0] = nums[0];
        for (int i = 1; i < nums.length; i++) {
            preMulti[i] = nums[i] * preMulti[i - 1];
        }

        int[] postMulti = new int[nums.length];
        postMulti[nums.length - 1] = nums[nums.length - 1];

        for (int i = nums.length - 2; i >= 0; i--) {
            postMulti[i] = nums[i] * postMulti[i + 1];
        }

        int[] ans = new int[nums.length];
        ans[0] = postMulti[1];
        for (int i = 1; i < nums.length-1; i++) {

            ans[i] = preMulti[i-1]*postMulti[i+1];
        }
ans[nums.length - 1] = preMulti[nums.length - 2];
        return ans;
    }
}
