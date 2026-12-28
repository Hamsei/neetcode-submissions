class Solution {
    public int characterReplacement(String s, int k) {

        HashMap<Character, Integer> map = new HashMap<>();

        int left = 0;

        int result = 0;

        char [] charArray = s.toCharArray();
        for(int right = 0; right < charArray.length; right ++){

            Character c = charArray[right];
            map.put(c, map.getOrDefault(c,0) + 1);

            int mostFreqChar = 0;

            for(Map.Entry<Character, Integer> character : map.entrySet()){
                mostFreqChar = Math.max(mostFreqChar, character.getValue());
            }

            int windowLength = right - left + 1;
            int neededReplacements = windowLength - mostFreqChar;

            while(neededReplacements > k){
                map.put(charArray[left], map.get(charArray[left]) - 1);
                left ++;
                mostFreqChar = 0;
                for(Map.Entry<Character, Integer> character : map.entrySet()){
                    mostFreqChar = Math.max(mostFreqChar, character.getValue());
                }
                windowLength = right - left + 1;
                neededReplacements = windowLength - mostFreqChar;
            }

            result = Math.max(result, windowLength);



        }

        return result;

        
    }
}
