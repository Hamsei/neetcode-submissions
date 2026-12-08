class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> mapforS = new HashMap<>(); 
        HashMap<Character, Integer> mapforT = new HashMap<>();

        for (char c : s.toCharArray()) {
            mapforS.put(c, mapforS.getOrDefault(c, 0) + 1);
        }

        for (char c : t.toCharArray()) {
            mapforT.put(c, mapforT.getOrDefault(c, 0) + 1);
        }

        if(mapforS.equals(mapforT)) {
            return true;
        }

        return false;


    }
}
