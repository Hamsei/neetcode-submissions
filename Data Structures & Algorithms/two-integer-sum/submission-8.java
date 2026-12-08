class Solution {
    public int[] twoSum(int[] nums, int target) {

        HashMap<Integer, Integer> numbers = new HashMap<>();
        int [] resultList = new int [2];

        for(int i = 0; i < nums.length; i ++){

            int num = nums[i];
            int difference = target - num;

            if(numbers.containsKey(difference)){
                int value = numbers.get(difference);
                    resultList[0] = value;
                    resultList[1] = i;
                    break;
                }

                numbers.put(num, i);
            

        }

        return resultList;

    }
}
