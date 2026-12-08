class Solution {
    public int removeElement(int[] nums, int val) {
        int k = 0;

        for(int i = 0; i < nums.length; i ++){
            int number = nums[i];

            if(number != val){
                nums[k] = number;
                k++;
            }
        }

        return k;

    }
}