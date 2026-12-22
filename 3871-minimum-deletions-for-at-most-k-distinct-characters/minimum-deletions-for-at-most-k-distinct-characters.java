class Solution {
    public int minDeletion(String s, int k) {

        HashMap<Character, Integer> map = new HashMap<>();

        // Count frequency of each character
        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // If distinct characters are already <= k
        if (map.size() <= k) {
            return 0;
        }

        // Store frequencies
        ArrayList<Integer> freq = new ArrayList<>(map.values());

        // Sort frequencies in ascending order
        Collections.sort(freq);

        int deletions = 0;
        int remove = map.size() - k;

        // Delete characters with smallest frequencies
        for (int i = 0; i < remove; i++) {
            deletions += freq.get(i);
        }

        return deletions;
    }
}