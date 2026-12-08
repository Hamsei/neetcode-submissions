class Solution {
    public int removeDuplicates(int[] nums) {
        int right = 1;
        int left = 1;
        int count = 1;
        while(right < nums.length){
            int number = nums[right-1];
            if(nums[right] == number){
                right+=1;
            }else{
                nums[left] = nums[right];
                left +=1;
                right +=1;
                count +=1;
            }
        }
        return count;
    }
}