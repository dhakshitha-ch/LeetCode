class Solution {
    public boolean isAnagram(String s, String t) {
        char [] arr = new char[26];
        if(s.length()!=t.length()){return false;}
        for(int i=0;i<s.length();i++)
        {
            char ch = s.charAt(i);
            arr[ch-'a']++;
        }
        for(int j=0;j<t.length();j++)
        {
            char c= t.charAt(j);
            arr[c-'a']--;
        }
        for(int i=0;i<26;i++)
        {
            if(arr[i]!=0)
            {
                return false;
            }
        }
        return true;
    }
}