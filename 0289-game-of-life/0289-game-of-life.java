class Solution {
    int dievalue=2;
    int livevalue=3;

    private int checklives(int i,int j,int[][] board){
        int c=0;
        int[][] dirs={{1,0},{-1,0},{0,1},{0,-1},{1,1},{1,-1},{-1,1},{-1,-1}};
        for(int[] dir:dirs){
            int x=i+dir[0];
            int y=j+dir[1];
            if(x>=0 && y>=0 && x<board.length && y<board[0].length){
                if(board[x][y]==1 || board[x][y]==dievalue) c++;
            }
        }
        return c;
    }
    
    public void gameOfLife(int[][] board) {
        int rows=board.length;
        int cols=board[0].length;
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                int lives=checklives(i,j,board);
                if(board[i][j]==0 && lives==3) board[i][j]=livevalue;
                else if(board[i][j]==1){
                    if(lives==2 || lives==3) continue;
                    if(lives<2 || lives>3) board[i][j]=dievalue;
                }
            }
        }
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                if(board[i][j]==dievalue) board[i][j]=0;
                if(board[i][j]==livevalue) board[i][j]=1;
            }
        }
        
    }
}