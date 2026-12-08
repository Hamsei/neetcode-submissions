class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {

        int max = 0;
        int left = 0;
        int currentStreak = 0;
        while(left < nums.length){
            int number = nums[left];
            if(number == 1){
                currentStreak += 1;
                if(currentStreak > max){
                    max = currentStreak;
                }
            }
            if(number == 0){
                currentStreak = 0;
            }

            left ++;

        }

        return max;

    }

    
        
}