class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans= new ArrayList<>();
        HashMap<String,List<String>> map = new HashMap<>();

        for(String i : strs)
        {
            char[] arr = i.toCharArray();
            Arrays.sort(arr);
            String key = new String(arr);
          map.putIfAbsent(key, new ArrayList<>());
           map.get(key).add(i);
        }
           ans.addAll(map.values());
        
        return ans;
    }
}