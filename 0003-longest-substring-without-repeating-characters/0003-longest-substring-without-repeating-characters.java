class Solution {
    public int lengthOfLongestSubstring(String s) {
        int len = s.length();
        String substring = "";
        int subLength = 0;
        int maxLength = 0;

        for (int i = 0; i < len; i++) {
            char c = s.charAt(i);
            if (substring.contains(String.valueOf(c))) {
                int lastOccurrence = substring.lastIndexOf(c);
                substring += c; 
                substring = substring.substring(lastOccurrence+1);                
            }
            else {
                substring += c;
            }
            subLength = substring.length();
            maxLength = Math.max(subLength, maxLength);
        }
        return maxLength;
    }
}