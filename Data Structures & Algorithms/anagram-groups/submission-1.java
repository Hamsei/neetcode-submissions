class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> anagrams = new HashMap<>();

        for(String word : strs){
            String sorted = Arrays.stream(word.split("")).sorted().collect(Collectors.joining(""));
            if(!anagrams.containsKey(sorted)){
                anagrams.put(sorted, new ArrayList<>());
            }
            anagrams.get(sorted).add(word);

        }

        List<List<String>> results = new ArrayList<>();
        for(List<String> sets: anagrams.values()){
            results.add(sets);
        }

        return results;
        
    }

}
