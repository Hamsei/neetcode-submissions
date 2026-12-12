class Solution {
    public int[] twoSum(int[] nums, int target) {
        int right = nums.length-1;
        int left = 0;

        int [] result = new int [2];

        Map<Integer,Integer> resultSet = new HashMap<>();

        while(left < right){
            int rightInt = nums[right];
            int leftInt = nums[left];
            int combined = rightInt + leftInt;
            if(combined > target){
                right--;
                continue;
            }else if(combined < target){
                left++;
                continue;
            }else{
                result[0] = left+1;
                result[1] = right+1;
                break;
            }
        }

        return result;


    }
}
