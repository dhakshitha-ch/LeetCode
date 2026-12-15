class Solution {
    void dfs(char [][] grid, boolean [][] visited , int i, int j )
    {
    
        visited[i][j]=true;
        int [] delRow={-1,1,0,0};
        int[]   delCol={0,0,-1,1};
            for(int k=0;k<4;k++)
            {
                  int newRow = i+delRow[k];
                  int newCol= j+delCol[k];

                  if(newRow >=0 && newRow< grid.length && newCol >=0 && newCol< grid[0].length && grid[newRow][newCol]=='1' && !visited[newRow][newCol])
                  {
                    visited[newRow][newCol]= true;
                    dfs(grid,visited,newRow,newCol);
                  }
            }

        
    }
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int count=0;
        boolean [][] visited = new boolean[n][m];
        for(int i =0;i<n;i++)
        {
            for(int j =0;j<m;j++)
            {
                if(grid[i][j]== '1' && !visited[i][j])
                {
                    count++;
                    dfs(grid,visited,i,j);
                }
            }
        }
        return count;
    }
}