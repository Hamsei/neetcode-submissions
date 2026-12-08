class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {

        int best = 0;
        int count = 0;
        for(int i = 0; i < nums.length; i ++){
            int number = nums[i];

            if(number == 1){
                count ++;
                if(count > best){
                    best = count;
                }
            }else{
                count = 0;
            }
        }

        return best; 

    }
        
}