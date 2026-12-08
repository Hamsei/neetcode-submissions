class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> freqMap = new HashMap<>();

        for(int i = 0; i < nums.length;i++){
            int value = nums[i];
            freqMap.put(value, freqMap.getOrDefault(value, 0) + 1);
        } 
        List<Integer> resultList = new ArrayList<>(freqMap.keySet());
        resultList.sort((a,b) -> freqMap.get(b) - freqMap.get(a));

        int [] results = new int [k];

        for(int j = 0; j < k; j ++){
            results[j] = resultList.get(j);
        }

        return results;
    }
}
