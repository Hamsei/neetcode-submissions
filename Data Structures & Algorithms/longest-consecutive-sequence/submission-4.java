class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numSet = new HashSet<>();

        if(nums.length == 0){
            return 0;
        }

        int longest = 1;
        int length = 1;
        int curr = 0;

        for(int num : nums){
            numSet.add(num);
        }

        for(int number : numSet){

            if(!numSet.contains(number-1)){
                curr = number;

                while(numSet.contains(curr+1)){
                    length++;
                    curr++;

                    if(length >= longest){
                        longest = length;
                    }
                }

            }
            length = 1;
        }

        return longest;



    }


}
