class Solution {
    public int[] productExceptSelf(int[] nums) {

        int [] tempLeft = new int[nums.length];
        int product = 1;

        for(int i = 0; i < nums.length; i ++){
            if(i == 0){

                tempLeft[i] = product;
                continue;
            }
            product = nums[i-1] * product;
            tempLeft[i] = product;
        }

        int [] tempRight = new int[nums.length];
        product = 1;
        for(int i = nums.length-1; i >= 0; i--){
            if(i == nums.length-1){
                tempRight[i] = product;
                continue;
            }

            product = nums[i+1] * product;
            tempRight[i] = product;

        }

        int [] resultArray = new int[nums.length];

        for(int i = 0; i < nums.length; i ++){

            int result = tempLeft[i] * tempRight[i];
            resultArray[i] = result;

        }

        return resultArray;

        
    }
}  
