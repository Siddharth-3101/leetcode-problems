class Solution {
    int[][] directions={{0,1},{0,-1},{1,0},{-1,0}};
    public boolean dfs(int row,int col,char[][] board,String word,int index){
        int m=board.length;
        int n=board[0].length;
        if(index==word.length()){
            return true;
        }
        if(row>=m||row<0||col<0||col>=n||word.charAt(index)!=board[row][col]||board[row][col]=='.'){
            return false;
        }
        char temp=board[row][col];
        board[row][col]='.';
        for(int[] dir:directions){
            int r=row+dir[0];
            int c=col+dir[1];
            if(dfs(r,c,board,word,index+1)){
                board[row][col]=temp;
                return true;
            }
        }
        board[row][col]=temp;
        return false;
    }
    public boolean exist(char[][] board, String word) {
        int m=board.length;
        int n=board[0].length;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(word.charAt(0)==board[i][j]){
                    if(dfs(i,j,board,word,0)){
                    return true;}
                }
            }
        }
        return false;
    }
}