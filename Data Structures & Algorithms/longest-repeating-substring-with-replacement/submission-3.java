class Solution {
    public int characterReplacement(String s, int k) {

        HashMap<Character, Integer> map = new HashMap<>();

        int left = 0;

        int result = 0;

        char[] charArray = s.toCharArray();
        for(int right = 0; right < charArray.length; right ++){

            Character c = charArray[right];
            map.put(c, map.getOrDefault(c,0) + 1);

            int windowLength = right - left + 1;
            int mostFreqCharacter = Collections.max(map.values());
            int permittedReplacement = windowLength - mostFreqCharacter;

            if(permittedReplacement > k){
                Character cLeft = charArray[left];
                map.put(cLeft, map.get(cLeft) - 1);
                left ++;

                windowLength = right - left + 1;
                mostFreqCharacter = Collections.max(map.values());
                permittedReplacement = windowLength - mostFreqCharacter;
            }

            result = Math.max(result, windowLength);

        }

        return result;

    }
}
