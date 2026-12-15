class Solution {
    private int m,n;
    private int[][] direction={{1,0},{-1,0},{0,1},{0,-1}};
    private void dfs(int i,int j,int[][] heights,boolean[][] visited){
        if(visited[i][j]) return;
        visited[i][j]=true;
        for(int[] dir:direction){
            int x=i+dir[0],y=j+dir[1];
            if(x<0 || x>=m || y<0 || y>=n) continue;
            if(heights[x][y]<heights[i][j]) continue;
            dfs(x,y,heights,visited);
        }
    }
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        m=heights.length;
        n=heights[0].length;
        boolean[][] pacific=new boolean[m][n];
        boolean[][] atlantic=new boolean[m][n];
        for(int j=0;j<n;j++) dfs(0,j,heights,pacific);
        for(int i=0;i<m;i++) dfs(i,0,heights,pacific);
        for(int j=0;j<n;j++) dfs(m-1,j,heights,atlantic);
        for(int i=0;i<m;i++) dfs(i,n-1,heights,atlantic);

        List<List<Integer>>res=new ArrayList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(pacific[i][j] && atlantic[i][j]) res.add(Arrays.asList(i,j));
            }
        }    
        return res;    
    }
}