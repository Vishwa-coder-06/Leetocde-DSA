class Solution {
    int robhouse(int[] nums,int idx,int n){
        int[] dp=new int[n+2];
        for(int i=n-1;i>=0;i--){
            int rob=nums[i]+dp[i+2];
            int notrob=dp[i+1];
            dp[i]=Math.max(rob,notrob);
        }
        return dp[idx];
    }
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1)return nums[n-1];
        int first=robhouse(nums,0,n-1);
        int last=robhouse(nums,1,n);
        return Math.max(first,last);
    }
}