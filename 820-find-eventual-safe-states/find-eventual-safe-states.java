class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
       int n = graph.length;
       ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
       for(int i=0;i<n;i++)
       {
        adj.add(new ArrayList<>());
       } 
       int [] outdegree =  new int[n];
       for(int i=0 ;i<n;i++)
       {
        outdegree[i]= graph[i].length;
        for(int neighbour : graph[i])
        {
            adj.get(neighbour).add(i);
        }
       }
      Queue<Integer> q = new LinkedList<>();

      for (int i = 0; i < n; i++) {
            if (outdegree[i] == 0) {
                q.add(i);
            }
        }
         boolean[] safe = new boolean[n];

        while (!q.isEmpty()) {

            int node = q.poll();
            safe[node] = true;

            for (int neighbour : adj.get(node)) {

                outdegree[neighbour]--;

                if (outdegree[neighbour] == 0) {
                    q.add(neighbour);
                }
            }
        }
List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (safe[i]) {
                ans.add(i);
            }
        }

        return ans;

    }
}