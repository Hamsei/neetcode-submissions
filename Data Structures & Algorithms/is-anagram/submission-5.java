class Solution {
    public boolean isAnagram(String s, String t) {
        List<String> sList = List.of(s.split("")).stream().sorted().toList();
        List<String> tList = List.of(t.split("")).stream().sorted().toList();
        return sList.equals(tList);

    }
}
