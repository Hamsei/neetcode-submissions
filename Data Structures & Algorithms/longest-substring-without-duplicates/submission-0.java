class Solution {
    public int lengthOfLongestSubstring(String s) {
        char[] charArray = s.toCharArray();
        int left = 0;
        int longestSubstring = 0;
        Set<Character> set = new HashSet<>();
        for(int right = 0; right < charArray.length; right++){
            while(set.contains(charArray[right])){
                set.remove(charArray[left]);
                left+=1;
            }
            set.add(charArray[right]);
            int distance = (right-left) + 1;
            if(distance > longestSubstring){
                longestSubstring = distance;
            }
        }
        return longestSubstring;
    }
}
