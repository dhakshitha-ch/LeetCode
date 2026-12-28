class Solution {
int dijkstra(int [][] heights , int n,int m ,int[][] distance)
{
    int [] dr ={-1,1,0,0};
    int [] dc ={0,0,1,-1};
    PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->Integer.compare(a[0],b[0]));

    pq.add(new int []{0,0,0});
    while(!pq.isEmpty())
    {
        int [] current= pq.poll();

        int effort = current[0];
        int row=current[1];
        int col = current[2];

        if(row == n-1 && col == m-1)
        {
            return effort;
        }
        if(effort > distance[row][col])
        {
            continue;
        }
        for(int i=0;i<4;i++)
        {
            int newRow = row+ dr[i];
            int newCol = col+dc[i];
                           if (newRow >= 0 && newRow < n &&
                           newCol >=0 && newCol <m){

            int edgeDifference = Math.abs(heights[row][col]- heights[newRow][newCol]);
            int newEffort = Math.max(effort , edgeDifference);
            if(newEffort < distance[newRow][newCol])
            {
                distance[newRow][newCol]=newEffort;
                pq.add(new int[]{newEffort,newRow,newCol});
            }
        }
    }
    }
    return 0;
}
    public int minimumEffortPath(int[][] heights) {
        int n = heights.length;
        int m = heights[0].length;

        int[][] distance = new int[n][m];
        for(int [] row : distance)
        {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        distance[0][0]=0;
         return dijkstra(heights, n,m,distance);
    }
}