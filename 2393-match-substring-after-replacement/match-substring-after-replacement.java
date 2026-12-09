class Solution {
    Map<Character ,List<Character>> map = new HashMap<>();
    public boolean canConvert(char start,char end)
    {
        if(start == end) return true;

        Queue<Character> q = new LinkedList<>();
        Set<Character> visited = new HashSet<>();
        q.add(start);
        visited.add(start);
        while(!q.isEmpty())
        {
            char curr = q.poll();
            for(char next : map.getOrDefault(curr,new ArrayList<>()))
            {
                if(next == end)
                {
                    return true;
                }
                if (!visited.contains(next))
                       {
                         visited.add(next);
                             q.add(next);
                          }
            }
        }
        return false;
    }
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Set<Character>[] map = new HashSet[128];

        for (int i = 0; i < 128; i++) {
            map[i] = new HashSet<>();
        }
        for(char [] m:mappings)
             { map[m[0]].add(m[1]);
        }
        int n = s.length();
        int m = sub.length();
        for(int i =0;i<=n-m;i++)
        {
            boolean valid =true;
            for(int j =0;j<m;j++)
            {
                char a= sub.charAt(j);
                char b = s.charAt(i+j);
                if(a!=b && !map[a].contains(b))
                {
                    valid=false;
                    break;
                }

            }
            if(valid)return true;
        }
        return false;
    }
}