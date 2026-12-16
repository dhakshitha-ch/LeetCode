class Solution {
    void bfs(int [][] mat , int [][] ans, Queue<int[]> q)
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
                       ans[newRow][newCol] == -1)
                        {
                    ans[newRow][newCol] = ans[r][c] + 1;

                    q.add(new int[]{newRow, newCol});
                        }
            }
           }
    }
    public int[][] updateMatrix(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;
        Queue<int[]> q= new LinkedList<>();
        int [][] ans= new int[n][m];
        for(int i=0;i<n;i++)
        {
            for(int j =0;j<m;j++)
            {
                if(mat[i][j]==0)
                {
                    q.add( new int[] {i,j});
                    ans[i][j]=0;
                }
                 else {
                    ans[i][j] = -1;
                }
            }
        }
    bfs(mat,ans,q);
    return ans;

    }
}