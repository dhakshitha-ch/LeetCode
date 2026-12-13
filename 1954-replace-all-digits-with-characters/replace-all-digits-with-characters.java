class Solution {
    public String replaceDigits(String s) {
        char arr[] = s.toCharArray();
        for(int i =0;i<arr.length;i++)
        {
            if(Character.isDigit(arr[i]))
            {
                int digit = arr[i] - '0';
                arr[i] = (char)(arr[i-1]+digit);
            }
        }
        return new String(arr);
    }
}