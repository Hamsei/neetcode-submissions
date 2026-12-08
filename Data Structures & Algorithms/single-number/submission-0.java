class Solution {
    public int singleNumber(int[] nums) {

        Set<Integer> resultSet = new HashSet<>();
        
        for(int n : nums){
            if(!resultSet.contains(n)){
                resultSet.add(n);
            }else{
                resultSet.remove(n);
            }
        }
        int result = 0;
        for(int i : resultSet){
            result = i;
        }
        return result;
    }
}
