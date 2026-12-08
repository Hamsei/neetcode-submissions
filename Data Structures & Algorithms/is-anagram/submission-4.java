class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        TreeMap<Character,Integer> mapforS = new TreeMap<>();
        TreeMap<Character,Integer> mapforT = new TreeMap<>();


        for(int i = 0; i < s.length(); i ++){
            char letterS = s.charAt(i);
            char letterT = t.charAt(i);

            mapforS.put(letterS, mapforS.getOrDefault(letterS, 0) +1);
            mapforT.put(letterT, mapforT.getOrDefault(letterT, 0) +1);
        }

        if(mapforS.equals(mapforT)){
            return true;
        }

        return false;
    }
}
