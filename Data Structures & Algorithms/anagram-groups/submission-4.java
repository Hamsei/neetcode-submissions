class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> anagrams = new HashMap<>();

        for(String word : strs){
            String sorted = Arrays.stream(word.split("")).sorted().collect(Collectors.joining(""));
 anagrams.computeIfAbsent(sorted, k -> new ArrayList<>())
                    .add(word);

        }

        return new ArrayList<>(anagrams.values());
        
    }

}
