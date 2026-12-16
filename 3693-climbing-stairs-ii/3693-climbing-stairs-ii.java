class Solution {
    int climb(int i,int[] costs,int[] memo){
        if(i==0) return 0;
        if(memo[i]!=-1) return memo[i];

        int os=climb(i-1,costs,memo)+costs[i-1]+1;
        int ts=Integer.MAX_VALUE,ths=Integer.MAX_VALUE;
        if(i>=2) ts=climb(i-2,costs,memo)+costs[i-1]+4;
        if(i>=3) ths=climb(i-3,costs,memo)+costs[i-1]+9;
        return memo[i]=Math.min(os,Math.min(ts,ths));
    }
    public int climbStairs(int n, int[] costs) {
        int[] memo=new int[n+1];
        Arrays.fill(memo,-1);
        return climb(n,costs,memo);
    }
}