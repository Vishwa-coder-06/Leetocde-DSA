class Solution {
    public boolean canPartition(int[] nums) {
        int totalsum=0;
        for(int num:nums) totalsum+=num;
        if(totalsum%2 !=0) return false;
        int tar=totalsum/2;
        boolean[] dp=new boolean[tar+1];
        dp[0]=true;
        for(int num:nums){
            for(int i=tar;i>=num;i--){
                dp[i]=dp[i]||dp[i-num];
            }
        }
        return dp[tar];
    }
}