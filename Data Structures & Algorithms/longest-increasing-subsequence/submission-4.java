class Solution {
    public int lengthOfLIS(int[] nums) {
        int[] dp = new int[nums.length];
        Arrays.fill(dp,1);
        int res = 1;
        for(int i = nums.length-2;i>=0;i--){
            for(int j = i+1;j<nums.length;j++){
                if(nums[i]<nums[j]){
                    dp[i] = Math.max(1+dp[j],dp[i]);
                }
            }
            res = Math.max(res,dp[i]);
        }
        for(int i =0; i<nums.length;i++){
            System.out.print(dp[i]+" ");
        }
        return res;
    }
}
