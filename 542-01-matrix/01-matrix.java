class Solution {
    void bfs(int [][] mat , boolean[][] visited , int [][] ans, Queue<int[]> q)
    {
          int n = mat.length;
        int m = mat[0].length;
        int[] delRow = {-1, 1, 0, 0};
        int[] delCol = {0, 0, -1, 1};
           while (!q.isEmpty()) 
           {
            int[] cell = q.poll();
            int r = cell[0];
            int c= cell[1];
            for(int k =0;k<4;k++)
            {
                int newRow=r+delRow[k];
                int newCol=c+delCol[k];

                if (newRow >= 0 && newRow < n &&
                        newCol >= 0 && newCol < m &&
                        !visited[newRow][newCol])
                        {
                            visited[newRow][newCol] = true;

                    ans[newRow][newCol] = ans[r][c] + 1;

                    q.add(new int[]{newRow, newCol});
                        }
            }
           }
    }
    public int[][] updateMatrix(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;
       boolean [][] visited = new boolean[n][m];
        Queue<int[]> q= new LinkedList<>();
        int [][] ans= new int[n][m];
        for(int i=0;i<n;i++)
        {
            for(int j =0;j<m;j++)
            {
                if(mat[i][j]==0)
                {
                    q.add( new int[] {i,j});
                    visited[i][j]=true;
                    ans[i][j]=0;
                }
            }
        }
    bfs(mat,visited,ans,q);
    return ans;

    }
}