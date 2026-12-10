class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numSet = new HashSet<>();
        if(nums.length == 0){
            return 0;
        }

        for(int num : nums){
            numSet.add(num);
        }

        int length = 1;
        int longestSequence = 1;
        int current = 0;

        for(int number : numSet){

            if(!numSet.contains(number-1)){

                current = number;
                while(numSet.contains(current+1)){
                    length ++;
                    current ++;
                    if(length >= longestSequence){
                        longestSequence = length;
                    }
                }
            }
            length = 1;
        }
        return longestSequence;


    }


}
