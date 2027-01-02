class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String, List<String>> map = new HashMap<>();

        for (String s : strs) {

            int[] freq = new int[26];

            // Count character frequencies
            for (int i = 0; i < s.length(); i++) {
                freq[s.charAt(i) - 'a']++;
            }

            // Generate unique frequency key
            StringBuilder key = new StringBuilder();

            for (int i = 0; i < 26; i++) {
                key.append(freq[i]).append("#");
            }

            String k = key.toString();

            // Create group if absent
            map.putIfAbsent(k, new ArrayList<>());

            // Add original string
            map.get(k).add(s);
        }

        return new ArrayList<>(map.values());
    }
}