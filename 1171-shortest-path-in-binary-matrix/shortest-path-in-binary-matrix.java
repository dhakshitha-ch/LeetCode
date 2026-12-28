class Solution {
    int bfs(int grid[][] ,int n,int m , boolean [][] visited)
    {
       int [] dr ={-1,-1,-1,0,0,1,1,1};
       int [] dc ={-1,0,1,-1,1,-1,0,1};
     Queue<int[]> q = new LinkedList<>();
     q.add(new int[]{0,0});
     visited[0][0]=true;
     int steps =1;
     while(!q.isEmpty())
     {
         int size = q.size();
         for(int j =0;j<size;j++)
         {
            int [] current =q.poll();
            int row = current[0];
            int col = current[1];

            if(row == n-1 && col ==m-1)
            {
                return steps;
            }
            for(int i =0;i<8;i++)
            {
                int newRow = row+dr[i];
                int newCol = col+dc[i];

                if(newRow >= 0 && newRow < n && newCol >=0 && newCol< m &&
                grid[newRow][newCol]==0 && !visited[newRow][newCol])
                {
                   visited[newRow][newCol]= true;
                   q.add(new int[]{newRow,newCol});
                }
            }
            
         }
         steps++;

     }
     return -1;


    }
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
      boolean  [][] visited = new boolean[n][m];
      if(grid[0][0] ==1 || grid[n-1][m-1]==1)
      {
        return -1;
      }
       
       return  bfs(grid,n,m,visited);
     
      
    }
}