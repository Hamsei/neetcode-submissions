class Solution {
    public int lengthOfLongestSubstring(String s) {

        if(s.length() == 1){
            return 1;
        }

        int longestSubstring = 0;
        Set<Character> setOfCharacters = new HashSet<>();
        int left = 0;
        char [] charArray = s.toCharArray();

        for(int right = 0; right < charArray.length; right ++){

            if(right == 0){
                setOfCharacters.add(charArray[right]);
                longestSubstring = 1;
                continue;
            }

            while(setOfCharacters.contains(charArray[right])){

                setOfCharacters.remove(charArray[left]);
                left ++;
            }


            setOfCharacters.add(charArray[right]);
            if(longestSubstring < setOfCharacters.size()){
                    longestSubstring = setOfCharacters.size();
            }
        }

        return longestSubstring;
    }
}
