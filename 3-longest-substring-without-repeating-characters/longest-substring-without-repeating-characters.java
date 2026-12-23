import java.util.HashMap;

class Solution {
    public int lengthOfLongestSubstring(String s) {
     int maxLength = 0;
     int left = 0;
     HashMap<Character, Integer> charIndexMap = new HashMap<>();
    for (int right = 0; right < s.length(); right++) {
    char currentChar = s.charAt(right);

if (charIndexMap.containsKey(currentChar) && charIndexMap.get(currentChar) >= left) {
      left = charIndexMap.get(currentChar) + 1;
 } charIndexMap.put(currentChar, right);
 maxLength = Math.max(maxLength, right - left + 1);
  }
  return maxLength;
    }
    }
                                                                                                                                                                                