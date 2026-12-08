class Solution {
    public int[] twoSum(int[] nums, int target) {
        int count = 0;
        HashMap<Integer,Integer> map = new HashMap<>(); 
        int [] list = new int[2];
        for(int i = 0; i < nums.length; i++){
            int difference = target - nums[i];
            if(map.containsKey(difference)){
                int index = map.get(difference);
                list[0] = index;
                list[1] = i;
            }
            map.put(nums[i],i);
        }

        return list;
    }
}
