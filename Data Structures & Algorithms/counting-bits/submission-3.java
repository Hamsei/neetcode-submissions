class Solution {
    public int[] countBits(int n) {
        if(n == 0){
            return new int[]{0};
        }
        

        int [] numbers = new int [n+1];
        numbers[0] = 0;
        numbers[1] = 1;
        for(int i = 2; i < numbers.length; i ++){

            int counter = 0;
            int number = i;

            while(number > 0){
                if((number&1) == 1){
                    counter++;
                }
                number = number >> 1;
            }
            numbers[i] = counter;

        }
        return numbers;
    }
}
