class Solution {
    public int[] twoSum(int[] nums, int target) {
        int [] resultArray = new int[]{0,0};
        Map<Integer, Integer> visited = new HashMap<>();
        for(int i = 0; i < nums.length; i++ ){
            int num = nums[i];
            int difference = target - num;
            if(visited.containsKey(difference)){
                if(difference >= num){
                    resultArray[0] = i;
                    resultArray[1] = visited.get(difference);
                }{
                    resultArray[0] = visited.get(difference);
                    resultArray[1] = i;
                }
                
            }else{
                visited.put(num, i);
            }
        }


        return resultArray;


    }
}
