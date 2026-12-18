class Solution {
    int go(int i,int j,int[][] dp,int[][] mat){
        if(i<0 || j<0) return 0;
        if(mat[i][j]==1) return 0;
        if(i==0 && j==0) return 1;
        if(dp[i][j]!=-1) return dp[i][j];
       
        int up=go(i-1,j,dp,mat);
        int left=go(i,j-1,dp,mat);
        return dp[i][j]=up+left;
    }
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m=obstacleGrid.length;
        int n=obstacleGrid[0].length;
        int[][] dp=new int[m][n];
        for(int[] row:dp) Arrays.fill(row,-1);
        return go(m-1,n-1,dp,obstacleGrid);
        
    }
}