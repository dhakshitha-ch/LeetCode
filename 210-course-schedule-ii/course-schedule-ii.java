class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        int [] ans = new int[numCourses];
        for(int i =0;i<numCourses;i++)
        {
            adj.add(new ArrayList<>());
        }
        int [] indegree = new int[numCourses];
        for(int [] p :prerequisites)
        {
            int course =p[0];
            int prerequisite =p[1];

            adj.get(prerequisite).add(course);
            indegree[course]++;
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i< numCourses;i++)
        {
            if(indegree[i]==0)
            {
                q.add(i);
            }
        }
        int count =0;
        while(!q.isEmpty())
        {
            int node = q.poll();
            ans[count]=node;
            count++;
            for(int neighbour : adj.get(node))
            {
                indegree[neighbour]--;

                if(indegree[neighbour] ==0)
                {
                    q.add(neighbour);
                }
            }
       }
       if(count == numCourses)
       {
           return ans;
       }
       else
       {
          return new int []{};
       }
    }
}