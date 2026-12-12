class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        Set<List<Integer>> sortedResult = new HashSet<>();
        Arrays.sort(nums);

        for(int i = 0; i < nums.length; i ++){
            int target = 0 - nums[i];

            if(i > 0 && nums[i] == nums[i-1]){
                continue;
            }

            if(i + 1 < nums.length){
                int left = i + 1; 
                int right = nums.length - 1;
                while(left < right){
                    int leftNum = nums[left];
                    int rightNum = nums[right];
                    int combined = leftNum + rightNum;
                    if(combined < target){
                        left ++;
                        continue;
                    }else if(combined > target){
                        right--;
                        continue;
                    }
                    if(combined == target){
                        List<Integer> triplets = List.of(nums[i], leftNum,rightNum);
                        sortedResult.add(triplets);
                    }
                    left ++;
                    right --;
                }
            }
        }
        return new ArrayList<>(sortedResult);
        
    }
}
