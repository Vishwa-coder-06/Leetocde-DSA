class Solution {
    public int arrangeCoins(int n) {
        int l=1,h=n,ans=1;
        while(l<=h){
            long mid=l+(h-l)/2;
            if((mid*(mid+1)/2)<=n) {
                ans=(int)mid;
                l=(int)mid+1;
            }
            else h=(int)mid-1;
        }
        return ans;
        
    }
}