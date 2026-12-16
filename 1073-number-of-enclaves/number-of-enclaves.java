class Solution {

    void dfs(int [][] grid ,boolean [][] visited , int row,int col)
    {
        int n = grid.length;
        int m = grid[0].length;
        visited[row][col]=true;

        int delRow[] ={-1,1,0,0};
        int delCol[]={0,0,-1,1};

        for(int i =0;i<4;i++)
        {
            int newRow = row+delRow[i];
            int newCol =col+delCol[i];

            if(newRow >= 0 && newRow < n &&
                newCol >= 0 && newCol < m &&
                grid[newRow][newCol] == 1 &&
                !visited[newRow][newCol])
                {
                    dfs(grid,visited,newRow,newCol);
                }
        }
    }
    public int numEnclaves(int[][] grid) {
      int n = grid.length;
      int m = grid[0].length;
     boolean[][] visited = new boolean[n][m];
      for(int i =0;i<n;i++)
      {
        for(int j =0;j<m;j++)
        {
            if((i==0 || j==0 || i== n-1 || j== m-1) && grid[i][j]== 1 )
         {
             dfs(grid,visited,i,j);  
         }
        }
      } 
      int count =0;
      for(int i =0;i<n;i++)
      {
        for(int j =0;j<m;j++)
        {
            if(grid[i][j]== 1 && !visited[i][j])
            {
                count++;
            }
        }
      } 

      return count;
    }
}