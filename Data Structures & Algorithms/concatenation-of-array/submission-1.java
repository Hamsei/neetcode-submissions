class Solution {
    public int[] getConcatenation(int[] nums) {
        int length = nums.length * 2;
        int[] ans = new int[length];
        int counter = 0; 
        for(int i = 0; i < nums.length; i ++){
            ans[i] = nums[i];
            counter++;
        }
        int newCount = 0;
        for(int i = counter; i < length; i++){
            ans[i] = nums[newCount];
            newCount++;
        }
        return ans; 
    }
}