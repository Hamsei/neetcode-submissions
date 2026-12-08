class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> freqMap = new HashMap<>();
        List<Integer>[] resultMap = new ArrayList[nums.length+1];
        for(int i : nums){
            freqMap.put(i, freqMap.getOrDefault(i,0) + 1);
        }

        for(Map.Entry<Integer,Integer> entry : freqMap.entrySet()){
            int number = entry.getKey();
            int frequence = entry.getValue();
            if(resultMap[frequence] == null){
                resultMap[frequence] = new ArrayList<>();
            }
            resultMap[frequence].add(number);
        }


        int [] results = new int[k];
        int counter = 0;

        for(int i = resultMap.length - 1; i >= 0; i --){
            if(resultMap[i] != null){
                for(int j : resultMap[i]){
                    if(counter == k){
                        break;
                    }
                    results[counter] = j;
                    counter ++;
                }
            }

        }

        return results;
    }
}
