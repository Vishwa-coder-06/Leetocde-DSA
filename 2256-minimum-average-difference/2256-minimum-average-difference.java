class Solution {
    public int minimumAverageDifference(int[] nums) {
        long totalSum=0;
        int n=nums.length;
        for(int num:nums) totalSum+=num;
        
        long leftSum=0;
        long mini=Long.MAX_VALUE;
        int res=0;
        for(int i=0;i<n;i++){
            leftSum+=nums[i];
            long rightSum=totalSum-leftSum;
            long leftavg=leftSum/(i+1);
            long rightavg=(i==n-1)?0:rightSum/(n-i-1);
            long diff=Math.abs(leftavg-rightavg);
            if(diff<mini){
                mini=diff;
                res=i;
                if(mini==0) return res;
            }
        }
        return res;
    }
}